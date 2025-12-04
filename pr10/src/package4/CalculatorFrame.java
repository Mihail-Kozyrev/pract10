package package4;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculatorFrame extends JFrame {
    private final JTextField display;
    private String operator;
    private double firstOperand;

    public CalculatorFrame() {
        setTitle("Simple Calculator");
        setSize(400, 600);
        setLayout(new BorderLayout());

        display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.PLAIN, 24));
        add(display, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 4));

        createButtons(buttonPanel);
        add(buttonPanel, BorderLayout.CENTER);
    }

    private void createButtons(JPanel panel) {
        String[] buttonLabels = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+"
        };

        for (String label : buttonLabels) {
            JButton button = new JButton(label);
            button.setFont(new Font("Arial", Font.PLAIN, 24));
            button.addActionListener(new ButtonClickListener());
            panel.add(button);
        }
    }

    private class ButtonClickListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent event) {
            String command = event.getActionCommand();

            if ("0123456789.".contains(command)) {
                display.setText(display.getText() + command);
            } else if (command.equals("=")) {
                double secondOperand = Double.parseDouble(display.getText());
                double result = performCalculation(firstOperand, secondOperand, operator);
                display.setText(String.valueOf(result));
            } else {
                firstOperand = Double.parseDouble(display.getText());
                operator = command;
                display.setText("");
            }
        }

        private double performCalculation(double first, double second, String op) {
            switch (op) {
                case "+":
                    return first + second;
                case "-":
                    return first - second;
                case "*":
                    return first * second;
                case "/":
                    if (second != 0) {
                        return first / second;
                    } else {
                        JOptionPane.showMessageDialog(CalculatorFrame.this, "Division by zero!");
                        return 0;
                    }
                default:
                    return second;
            }
        }
    }
}

