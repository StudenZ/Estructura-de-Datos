package model;
public class Stack {
    private Node top;

    public Stack() {
        top = null;
    }
    public boolean isEmpty() {
        return top == null;
    }
    public void push(String element) {
        Node newNode = new Node(element);
        newNode.setNext(top);
        top = newNode;
    }
    public String pop() throws Exception {
        if (isEmpty()) {
            throw new Exception("Stack is empty");
        }
        String value = top.getData();
        top = top.getNext();
        return value;
    }
    public String peek() throws Exception {
        if (isEmpty()) {
            throw new Exception("Stack is empty");
        }
        return top.getData();
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node current = top;
        while (current != null) {
            sb.append(current.getData()).append(" ");
            current = current.getNext();
        }
        return sb.toString().trim();
    }
}
