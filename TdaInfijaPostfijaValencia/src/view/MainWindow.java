package view;

import controller.NotationConverter;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * Distinct GUI design for Expression Converter and Evaluator (MVC)
 * - Side control panel for buttons
 * - Compact and balanced layout
 * - Blue-gray modern color theme
 */
public class MainWindow extends JFrame {

    private JTextField inputField;
    private JButton btnToPostfix, btnEvaluate, btnToPrefix, btnClear;
    private JTextArea outputArea;
    private NotationConverter controller;

    public MainWindow() {
        super("Expression Converter and Evaluator (MVC)");
        controller = new NotationConverter();
        initComponents();
    }

    private void initComponents() {
        // ======= WINDOW SETTINGS =======
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 520);
        setLocationRelativeTo(null);
        setResizable(false);

        // ======= COLORS & FONT =======
        Color mainBg = new Color(240, 242, 245);
        Color sideColor = new Color(50, 80, 120);
        Color btnColor = new Color(72, 149, 239);
        Font font = new Font("Segoe UI", Font.PLAIN, 14);

        // ======= MAIN PANEL =======
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(mainBg);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        add(mainPanel);

        // ======= LEFT SIDE MENU =======
        JPanel sidePanel = new JPanel();
        sidePanel.setBackground(sideColor);
        sidePanel.setLayout(new GridLayout(6, 1, 8, 8));
        sidePanel.setPreferredSize(new Dimension(220, 0));

        JLabel lblMenu = new JLabel("Options", SwingConstants.CENTER);
        lblMenu.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblMenu.setForeground(Color.WHITE);

        btnToPostfix = createButton("Convert to Postfix", btnColor);
        btnEvaluate = createButton("Evaluate Postfix", btnColor);
        btnToPrefix = createButton("Convert to Prefix", btnColor);
        btnClear = createButton("Clear Output", new Color(220, 80, 80));

        sidePanel.add(lblMenu);
        sidePanel.add(btnToPostfix);
        sidePanel.add(btnEvaluate);
        sidePanel.add(btnToPrefix);
        sidePanel.add(btnClear);

        mainPanel.add(sidePanel, BorderLayout.WEST);

        // ======= TOP AREA (INPUT + TITLE) =======
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBackground(mainBg);
        JLabel lblTitle = new JLabel("Expression Converter and Evaluator");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitle.setForeground(new Color(40, 80, 140));

        JLabel lblInput = new JLabel("Enter infix expression:");
        lblInput.setFont(font);
        inputField = new JTextField();
        inputField.setFont(font);

        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        inputPanel.setBackground(mainBg);
        inputPanel.add(lblInput, BorderLayout.WEST);
        inputPanel.add(inputField, BorderLayout.CENTER);

        topPanel.add(lblTitle, BorderLayout.NORTH);
        topPanel.add(inputPanel, BorderLayout.SOUTH);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        // ======= OUTPUT AREA =======
        outputArea = new JTextArea();
        outputArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        outputArea.setEditable(false);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        outputArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Output"));
        scrollPane.setPreferredSize(new Dimension(600, 400));

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // ======= BUTTON ACTIONS =======
        btnToPostfix.addActionListener((ActionEvent e) -> convertToPostfix());
        btnEvaluate.addActionListener((ActionEvent e) -> evaluatePostfix());
        btnToPrefix.addActionListener((ActionEvent e) -> convertToPrefix());
        btnClear.addActionListener((ActionEvent e) -> outputArea.setText(""));
    }

    // ======= BUTTON FACTORY =======
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return button;
    }

    // ======= BUTTON ACTION METHODS =======
    private void convertToPostfix() {
        String infix = inputField.getText().trim();
        if (infix.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter an infix expression.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String postfix = controller.convertToPostfix(infix);
        outputArea.setText("Infix: " + infix + "\nPostfix: " + postfix + "\n");
    }

    private void evaluatePostfix() {
        String infix = inputField.getText().trim();
        if (infix.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter an infix expression.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String postfix = controller.convertToPostfix(infix);
        double result = controller.evaluatePostfix(postfix);
        String steps = controller.getSteps();

        outputArea.setText("Infix: " + infix +
                "\nPostfix: " + postfix +
                "\n\nEvaluation Steps:\n" + steps +
                "\nResult: " + result);
    }

    private void convertToPrefix() {
        String infix = inputField.getText().trim();
        if (infix.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter an infix expression.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String prefix = controller.convertToPrefix(infix);
        outputArea.setText("Infix: " + infix + "\nPrefix: " + prefix + "\n");
    }

    // ======= MAIN METHOD =======
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow();
            window.setVisible(true);
        });
    }
}
