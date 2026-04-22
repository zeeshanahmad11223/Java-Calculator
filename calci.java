import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator extends JFrame {
    private JTextField display;
    private double num1 = 0, num2 = 0, result = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    public Calculator() {
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setSize(300, 400);
        setLocationRelativeTo(null);

        // Display
        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setPreferredSize(new Dimension(280, 60));
        add(display, BorderLayout.NORTH);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 5, 5));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Button labels
        String[] buttonLabels = {
            "C", "±", "%", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ".", "=", ""
        };

        for (String label : buttonLabels) {
            JButton button = createButton(label);
            buttonPanel.add(button);
        }

        add(buttonPanel, BorderLayout.CENTER);
    }

    private JButton createButton(String label) {
        JButton button = new JButton(label);
        button.setFont(new Font("Arial", Font.BOLD, 18));
        button.setFocusPainted(false);

        // Style for number buttons
        if (label.matches("[0-9.]")) {
            button.setBackground(new Color(240, 240, 240));
            button.setForeground(Color.BLACK);
        }
        // Style for operator buttons
        else if (label.matches("[+×÷-]")) {
            button.setBackground(new Color(255, 165, 0));
            button.setForeground(Color.WHITE);
        }
        // Style for equals button
        else if (label.equals("=")) {
            button.setBackground(new Color(0, 150, 255));
            button.setForeground(Color.WHITE);
        }
        // Style for clear and other function buttons
        else {
            button.setBackground(new Color(200, 200, 200));
            button.setForeground(Color.BLACK);
        }

        button.addActionListener(new CalculatorListener());
        return button;
    }

    private class CalculatorListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();

            switch (command) {
                case "0":
                case "1":
                case "2":
                case "3":
                case "4":
                case "5":
                case "6":
                case "7":
                case "8":
                case "9":
                case ".":
                    numberAction(command);
                    break;
                case "+":
                case "-":
                case "×":
                case "÷":
                    operatorAction(command);
                    break;
                case "=":
                    equalsAction();
                    break;
                case "C":
                    clearAction();
                    break;
                case "±":
                    plusMinusAction();
                    break;
                case "%":
                    percentAction();
                    break;
            }
        }
    }

    private void numberAction(String number) {
        if (startNewNumber) {
            display.setText(number);
            startNewNumber = false;
        } else {
            if (number.equals(".") && display.getText().contains(".")) {
                return;
            }
            display.setText(display.getText() + number);
        }
    }

    private void operatorAction(String newOperator) {
        num1 = Double.parseDouble(display.getText());
        operator = newOperator;
        startNewNumber = true;
    }

    private void equalsAction() {
        if (!operator.isEmpty()) {
            num2 = Double.parseDouble(display.getText());
            switch (operator) {
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "×":
                    result = num1 * num2;
                    break;
                case "÷":
                    if (num2 != 0) {
                        result = num1 / num2;
                    } else {
                        display.setText("Error");
                        return;
                    }
                    break;
            }
            display.setText(String.format("%.2f", result));
            operator = "";
            startNewNumber = true;
        }
    }

    private void clearAction() {
        display.setText("0");
        num1 = 0;
        num2 = 0;
        result = 0;
        operator = "";
        startNewNumber = true;
    }

    private void plusMinusAction() {
        double currentValue = Double.parseDouble(display.getText());
        currentValue = -currentValue;
        display.setText(String.format("%.2f", currentValue));
    }

    private void percentAction() {
        double currentValue = Double.parseDouble(display.getText());
        currentValue = currentValue / 100;
        display.setText(String.format("%.2f", currentValue));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new Calculator().setVisible(true);
        });
    }
}