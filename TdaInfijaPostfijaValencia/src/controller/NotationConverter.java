package controller;

import model.Stack;

public class NotationConverter {

    private StringBuilder steps;

    public NotationConverter() {
        steps = new StringBuilder();
    }
    //INFIX TO POSTFIX CONVERSION
    public String convertToPostfix(String infix) {
        if (infix == null) return "";
        StringBuilder output = new StringBuilder();
        Stack operatorStack = new Stack();
        int i = 0;
        while (i < infix.length()) {
            char c = infix.charAt(i);
            if (Character.isWhitespace(c)) {
                i++;
                continue;
            }
            //Numbers (with decimals)
            if (Character.isDigit(c) || c == '.') {
                StringBuilder number = new StringBuilder();
                while (i < infix.length() && (Character.isDigit(infix.charAt(i)) || infix.charAt(i) == '.')) {
                    number.append(infix.charAt(i));
                    i++;
                }
                output.append(number).append(" ");
                continue;
            }

            
            //Variables (letters)
            if (Character.isLetter(c)) {
                StringBuilder variable = new StringBuilder();
                while (i < infix.length() && Character.isLetterOrDigit(infix.charAt(i))) {
                    variable.append(infix.charAt(i));
                    i++;
                }
                output.append(variable).append(" ");
                continue;
            }

            //Opening parenthesis
            if (c == '(') {
                operatorStack.push(String.valueOf(c));
                i++;
                continue;
            }

            //Closing parenthesis
            if (c == ')') {
                try {
                    while (!operatorStack.isEmpty() && !operatorStack.peek().equals("(")) {
                        output.append(operatorStack.pop()).append(" ");
                    }
                    if (!operatorStack.isEmpty() && operatorStack.peek().equals("(")) {
                        operatorStack.pop(); // remove '('
                    }
                } catch (Exception e) {
                    //Ignore errors for malformed expressions
                }
                i++;
                continue;
            }

            //Operators
            if (isOperator(c)) {
                try {
                    while (!operatorStack.isEmpty() && !operatorStack.peek().equals("(") &&
                           shouldPop(operatorStack.peek().charAt(0), c)) {
                        output.append(operatorStack.pop()).append(" ");
                    }
                } catch (Exception e) {
                    //Ignore
                }
                operatorStack.push(String.valueOf(c));
                i++;
                continue;
            }

            i++;
        }

        try {
            while (!operatorStack.isEmpty()) {
                String top = operatorStack.pop();
                if (!top.equals("(") && !top.equals(")")) {
                    output.append(top).append(" ");
                }
            }
        } catch (Exception e) {
            //Ignore
        }

        return output.toString().trim();
    }

    private boolean shouldPop(char topOp, char incomingOp) {
        int pTop = stackPriority(topOp);
        int pIncoming = infixPriority(incomingOp);

        if (topOp == '^' && incomingOp == '^') {
            //Right-associative
            return pTop > pIncoming;
        } else {
            //Left-associative
            return pTop >= pIncoming;
        }
    }
    
    // POSTFIX EVALUATION
    public double evaluatePostfix(String postfix) {
        steps.setLength(0);
        if (postfix == null || postfix.trim().isEmpty()) {
            return 0.0;
        }

        Stack stack = new Stack();
        String[] tokens = postfix.trim().split("\\s+");

        for (String token : tokens) {
            if (token.isEmpty()) continue;

            if (isNumber(token)) {
                stack.push(token);
                steps.append("Push ").append(token).append("\n");
            } else if (token.length() == 1 && isOperator(token.charAt(0))) {
                try {
                    String bStr = stack.pop();
                    String aStr = stack.pop();
                    double b = Double.parseDouble(bStr);
                    double a = Double.parseDouble(aStr);
                    double result = operate(a, token.charAt(0), b);
                    stack.push(String.valueOf(result));
                    steps.append("Apply ").append(token).append(": ").append(a)
                         .append(" ").append(token).append(" ").append(b)
                         .append(" = ").append(result).append("\n");
                } catch (Exception e) {
                    steps.append("Error: ").append(e.getMessage()).append("\n");
                    return Double.NaN;
                }
            } else {
                stack.push(token);
                steps.append("Push variable ").append(token).append("\n");
            }
        }

        try {
            String finalResult = stack.pop();
            steps.append("Final result: ").append(finalResult).append("\n");
            return Double.parseDouble(finalResult);
        } catch (Exception e) {
            steps.append("Evaluation error: ").append(e.getMessage()).append("\n");
            return Double.NaN;
        }
    }

    public String getSteps() {
        return steps.toString();
    }

    // PREFIX CONVERSION (Challenge)
    public String convertToPrefix(String infix) {
        if (infix == null || infix.trim().isEmpty()) return "";
        StringBuilder reversed = new StringBuilder();

        // Reverse and swap parentheses
        for (int i = infix.length() - 1; i >= 0; i--) {
            char c = infix.charAt(i);
            if (c == '(') reversed.append(')');
            else if (c == ')') reversed.append('(');
            else reversed.append(c);
        }

        String reversedPostfix = convertToPostfix(reversed.toString());
        String[] tokens = reversedPostfix.split("\\s+");
        StringBuilder prefix = new StringBuilder();
        for (int i = tokens.length - 1; i >= 0; i--) {
            prefix.append(tokens[i]);
            if (i != 0) prefix.append(" ");
        }
        return prefix.toString();
    }

    // UTILITIES
    public boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    public double operate(double a, char op, double b) {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/': return a / b;
            case '^': return Math.pow(a, b);
            default: throw new IllegalArgumentException("Invalid operator: " + op);
        }
    }

    public int infixPriority(char op) {
        switch (op) {
            case '+':
            case '-': return 1;
            case '*':
            case '/': return 2;
            case '^': return 4;
            default: return 0;
        }
    }

    public int stackPriority(char op) {
        switch (op) {
            case '+':
            case '-': return 1;
            case '*':
            case '/': return 2;
            case '^': return 3;
            default: return 0;
        }
    }

    private boolean isNumber(String token) {
        try {
            Double.parseDouble(token);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
