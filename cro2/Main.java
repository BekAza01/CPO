import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {

    // Калькулятор логикасы (ішкі класс)
    static class Calculator {
        public double add(double a, double b) { return a + b; }
        public double subtract(double a, double b) { return a - b; }
        public double multiply(double a, double b) { return a * b; }
        public double divide(double a, double b) {
            if (b == 0) throw new IllegalArgumentException("0-ге бөлуге болмайды!");
            return a / b;
        }
    }

    // GUI интерфейсі
    static class CalculatorGUI extends JFrame {
        private JTextField displayField;
        private Calculator calculator;
        private double currentValue = 0;
        private String currentOperator = "";
        private boolean startNewNumber = true;

        public CalculatorGUI() {
            calculator = new Calculator();
            setTitle("Калькулятор");
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setSize(350, 450);
            setLocationRelativeTo(null);
            setResizable(false);
            initUI();
        }

        private void initUI() {
            displayField = new JTextField();
            displayField.setFont(new Font("Arial", Font.BOLD, 30));
            displayField.setHorizontalAlignment(JTextField.RIGHT);
            displayField.setEditable(false);
            add(displayField, BorderLayout.NORTH);

            JPanel buttonPanel = new JPanel();
            buttonPanel.setLayout(new GridLayout(4, 4, 5, 5));

            String[] buttons = {
                    "7", "8", "9", "/",
                    "4", "5", "6", "*",
                    "1", "2", "3", "-",
                    "0", "C", "=", "+"
            };

            for (String text : buttons) {
                JButton button = new JButton(text);
                button.setFont(new Font("Arial", Font.BOLD, 20));
                button.addActionListener(new ButtonClickListener());
                buttonPanel.add(button);
            }

            add(buttonPanel, BorderLayout.CENTER);
        }

        private class ButtonClickListener implements ActionListener {
            @Override
            public void actionPerformed(ActionEvent e) {
                String command = e.getActionCommand();

                if (command.charAt(0) >= '0' && command.charAt(0) <= '9') {
                    if (startNewNumber) {
                        displayField.setText(command);
                        startNewNumber = false;
                    } else {
                        displayField.setText(displayField.getText() + command);
                    }
                } else if (command.equals("C")) {
                    displayField.setText("");
                    currentValue = 0;
                    currentOperator = "";
                    startNewNumber = true;
                } else if (command.equals("=")) {
                    if (!currentOperator.isEmpty() && !startNewNumber) {
                        double secondNumber = Double.parseDouble(displayField.getText());
                        double result = 0;
                        try {
                            switch (currentOperator) {
                                case "+": result = calculator.add(currentValue, secondNumber); break;
                                case "-": result = calculator.subtract(currentValue, secondNumber); break;
                                case "*": result = calculator.multiply(currentValue, secondNumber); break;
                                case "/": result = calculator.divide(currentValue, secondNumber); break;
                            }
                            displayField.setText(String.valueOf(result));
                            currentValue = result;
                            currentOperator = "";
                            startNewNumber = true;
                        } catch (IllegalArgumentException ex) {
                            displayField.setText("Қате: " + ex.getMessage());
                            startNewNumber = true;
                        }
                    }
                } else {
                    if (!startNewNumber) {
                        currentValue = Double.parseDouble(displayField.getText());
                        currentOperator = command;
                        startNewNumber = true;
                    }
                }
            }
        }
    }

    // БАСТЫ МӘІН (main) - іске қосу нүктесі
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CalculatorGUI().setVisible(true);
        });
    }
}