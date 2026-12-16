package calsimanagment;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class AdvancedCalculator {

    static String currentInput = "";
    static double firstNumber = 0;
    static String operator = "";
    static boolean startNewNumber = false;
    static StringBuilder calculationHistory = new StringBuilder();
    static JTextArea historyArea;

    public static double calculate(double first, double second, String operator) {

        double result = 0;

        switch (operator) {

            case "+":
                result = first + second;
                break;

            case "−":
                result = first - second;
                break;

            case "×":
                result = first * second;
                break;

            case "÷":
                if (second == 0) {
                    throw new ArithmeticException("Cannot divide by zero");
                }
                result = first / second;
                break;
        }

        return result;
    }
    // Square Method
    public static double square(double number) {
        return number * number;
    }

    // Cube Method
    public static double cube(double number) {
        return number * number * number;
    }

    // Format Result Method
    public static String formatResult(double result) {

        if (result == (long) result) {
            return String.valueOf((long) result);
        } else {
            return String.valueOf(result);
        }
    }

    public static void main(String[] args) {

        // Main Window
        JFrame frame = new JFrame("Smart Calculator | Advanced Java Swing");

        frame.setSize(400, 850);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);

        // Colors
        Color background = new Color(22, 28, 40);
        Color panelColor = new Color(41, 54, 75);
        Color blue = new Color(50, 108, 218);
        Color white = Color.WHITE;

        frame.getContentPane().setBackground(background);

        // Heading
        JLabel heading = new JLabel("SMART CALCULATOR");

        heading.setBounds(30, 25, 330, 40);
        heading.setFont(new Font("Arial", Font.BOLD, 23));
        heading.setForeground(blue);
        heading.setHorizontalAlignment(SwingConstants.CENTER);

        // Display Screen
        JTextField display = new JTextField("0");

        display.setBounds(25, 90, 335, 90);
        display.setFont(new Font("Arial", Font.BOLD, 25));
        display.setForeground(white);
        display.setBackground(new Color(15, 23, 38));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);

        display.setBorder(
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        );

        // History Heading
        JLabel historyLabel = new JLabel("CALCULATION HISTORY");

        historyLabel.setBounds(25, 600, 220, 25);
        historyLabel.setFont(new Font("Arial", Font.BOLD, 16));
        historyLabel.setForeground(blue);

        // History Area
        historyArea = new JTextArea();

        historyArea.setFont(new Font("Arial", Font.PLAIN, 14));
        historyArea.setForeground(Color.WHITE);
        historyArea.setBackground(panelColor);
        historyArea.setEditable(false);

        // Scroll Pane
        JScrollPane historyScroll = new JScrollPane(historyArea);

        historyScroll.setBounds(25, 635, 335, 130);

        // Clear History Button
        JButton clearHistoryButton = new JButton("Clear");

        clearHistoryButton.setBounds(270, 600, 90, 25);
        clearHistoryButton.setFont(new Font("Arial", Font.BOLD, 12));
        clearHistoryButton.setForeground(Color.WHITE);
        clearHistoryButton.setBackground(blue);
        clearHistoryButton.setFocusPainted(false);

        clearHistoryButton.addActionListener(e -> {
            historyArea.setText("");
        });

        // Button Panel
        JPanel buttonPanel = new JPanel();

        buttonPanel.setBounds(25, 210, 335, 320);
        buttonPanel.setLayout(new GridLayout(5, 4, 10, 10));

        buttonPanel.setBackground(background);

        // Button Names
        String[] buttons = {
                "AC", "DEL", "%", "÷",
                "7", "8", "9", "×",
                "4", "5", "6", "−",
                "1", "2", "3", "+",
                "+/-", "0", ".", "="
        };


        // Create Buttons
        for (String text : buttons) {

            JButton btn = new JButton(text);

            btn.setFont(new Font("Arial", Font.BOLD, 20));
            btn.setForeground(Color.WHITE);

            if ("AC".equals(text) || "DEL".equals(text)) {

                btn.setBackground(new Color(35, 75, 130));

            } else if ("%".equals(text) || "÷".equals(text)
                    || "×".equals(text) || "−".equals(text)
                    || "+".equals(text) || "=".equals(text)) {

                btn.setBackground(blue);

            } else {
                btn.setBackground(panelColor);
            }

            btn.setFocusPainted(false);

            Color originalColor = btn.getBackground();
            Color hoverColor = new Color(75, 130, 230);

            btn.addMouseListener(new java.awt.event.MouseAdapter() {

                @Override
                public void mouseEntered(java.awt.event.MouseEvent e) {
                    btn.setBackground(hoverColor);
                }

                @Override
                public void mouseExited(java.awt.event.MouseEvent e) {
                    btn.setBackground(originalColor);
                }
            });

            // Button Click Event

            Color pressedColor = new Color(30, 75, 160);

            btn.getModel().addChangeListener(e -> {
                if (btn.getModel().isPressed()) {
                    btn.setBackground(pressedColor);
                } else if (btn.getModel().isRollover()) {
                    btn.setBackground(hoverColor);
                } else {
                    btn.setBackground(originalColor);
                }
            });

            btn.addActionListener(e -> {

                String value = btn.getText();

                // Number and Decimal Buttons
                if (value.matches("[0-9]") || value.equals(".")) {

                    if (startNewNumber) {
                        currentInput = "";
                        startNewNumber = false;
                    }

                    if (value.equals(".") && currentInput.contains(".")) {
                        return;
                    }

                    if (currentInput.isEmpty() && value.equals(".")) {
                        currentInput = "0";
                    }

                    currentInput += value;
                    display.setText(currentInput);

                }

                // AC Button
                else if (value.equals("AC")) {

                    currentInput = "";
                    firstNumber = 0;
                    operator = "";
                    startNewNumber = false;

                    display.setText("0");

                }

                // DEL Button
                else if (value.equals("DEL")) {

                    if (!currentInput.isEmpty() && !startNewNumber) {
                        currentInput = currentInput.substring(
                                0, currentInput.length() - 1
                        );
                    }

                    display.setText(
                            currentInput.isEmpty() ? "0" : currentInput
                    );

                }

                // Arithmetic Operators
                else if (value.equals("+") || value.equals("−")
                        || value.equals("×") || value.equals("÷")) {

                    if (!currentInput.isEmpty()) {
                        firstNumber = Double.parseDouble(currentInput);
                    }

                    operator = value;
                    startNewNumber = true;

                }

                else if (value.equals("%")) {
                    if (!currentInput.isEmpty()) {
                        double number = Double.parseDouble(currentInput);
                        number = number / 100;
                        currentInput = String.valueOf(number);
                        display.setText(currentInput);
                        startNewNumber = true;
                    }
                }

                else if (value.equals("+/-")) {
                    if (!currentInput.isEmpty()) {
                        double number = Double.parseDouble(currentInput);
                        number = number * -1;
                        currentInput = String.valueOf(number);
                        display.setText(currentInput);
                    }
                }

                // Equal Button
                else if (value.equals("=")) {

                    if (!currentInput.isEmpty() && !operator.isEmpty()) {

                        double secondNumber =
                                Double.parseDouble(currentInput);

                        double result;

                        try {
                            result = calculate(firstNumber, secondNumber, operator);

                        } catch (ArithmeticException ex) {

                            display.setText("Cannot divide by zero");

                            currentInput = "";
                            operator = "";
                            startNewNumber = true;

                            return;
                        }

                        if (result == (long) result) {
                            currentInput = String.valueOf((long) result);
                        } else {
                            currentInput = String.valueOf(result);
                        }
                        display.setText(currentInput);

                        java.text.DecimalFormat df =
                                new java.text.DecimalFormat("0.##########");

                        historyArea.append(
                                df.format(firstNumber) + " " + operator + " " +
                                        df.format(secondNumber) + " = " + currentInput + "\n"
                        );

                        operator = "";
                        startNewNumber = true;
                    }
                }
            });

            buttonPanel.add(btn);

        } // for loop ends here

        // Square and Cube Panel
        JPanel squareCubePanel = new JPanel();

        squareCubePanel.setBounds(25, 540, 335, 45);
        squareCubePanel.setLayout(new GridLayout(1, 2, 10, 10));
        squareCubePanel.setBackground(background);

// Square Button
        JButton squareButton = new JButton("x²");

// Cube Button
        JButton cubeButton = new JButton("x³");

// Button Styling
        squareButton.setFont(new Font("Arial", Font.BOLD, 18));
        cubeButton.setFont(new Font("Arial", Font.BOLD, 18));

        squareButton.setForeground(Color.WHITE);
        cubeButton.setForeground(Color.WHITE);

        squareButton.setBackground(blue);
        cubeButton.setBackground(blue);

        squareButton.setFocusPainted(false);
        cubeButton.setFocusPainted(false);

        // Hover and Pressed Effects
        JButton[] specialButtons = {squareButton, cubeButton};

        for (JButton btn : specialButtons) {

            Color originalColor = btn.getBackground();
            Color hoverColor = new Color(75, 130, 230);
            Color pressedColor = new Color(30, 75, 160);

            btn.addMouseListener(new java.awt.event.MouseAdapter() {

                @Override
                public void mouseEntered(java.awt.event.MouseEvent e) {
                    btn.setBackground(hoverColor);
                }

                @Override
                public void mouseExited(java.awt.event.MouseEvent e) {
                    btn.setBackground(originalColor);
                }
            });

            btn.getModel().addChangeListener(e -> {

                if (btn.getModel().isPressed()) {
                    btn.setBackground(pressedColor);

                } else if (btn.getModel().isRollover()) {
                    btn.setBackground(hoverColor);

                } else {
                    btn.setBackground(originalColor);
                }
            });
        }

        squareCubePanel.add(squareButton);
        squareCubePanel.add(cubeButton);

        // Square Button Functionality
        squareButton.addActionListener(e -> {

            if (currentInput.isEmpty()) {
                return;
            }

            double number = Double.parseDouble(currentInput);
            double result = square(number);

            String formattedResult = formatResult(result);

            historyArea.append(number + "² = " + formattedResult + "\n");

            currentInput = formattedResult;
            display.setText(currentInput);
            startNewNumber = true;
        });

// Cube Button Functionality
        cubeButton.addActionListener(e -> {

            if (currentInput.isEmpty()) {
                return;
            }

            double number = Double.parseDouble(currentInput);
            double result = cube(number);

            String formattedResult = formatResult(result);

            historyArea.append(number + "³ = " + formattedResult + "\n");

            currentInput = formattedResult;
            display.setText(currentInput);
            startNewNumber = true;
        });

        // Add Components
        frame.add(heading);
        frame.add(display);
        frame.add(historyLabel);
        frame.add(historyScroll);
        frame.add(buttonPanel);
        frame.add(squareCubePanel);
        frame.add(clearHistoryButton);


        // Keyboard Listener
        frame.addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent e) {

                char key = e.getKeyChar();

                // Number and Decimal
                if (Character.isDigit(key) || key == '.') {

                    if (startNewNumber) {
                        currentInput = "";
                        startNewNumber = false;
                    }

                    if (key == '.' && currentInput.contains(".")) {
                        return;
                    }

                    if (key == '.' && currentInput.isEmpty()) {
                        currentInput = "0";
                    }

                    currentInput += key;
                    display.setText(currentInput);
                }

                // Addition
                else if (key == '+') {
                    if (!currentInput.isEmpty()) {
                        firstNumber = Double.parseDouble(currentInput);
                        operator = "+";
                        startNewNumber = true;
                    }
                }

                // Subtraction
                else if (key == '-') {
                    if (!currentInput.isEmpty()) {
                        firstNumber = Double.parseDouble(currentInput);
                        operator = "−";
                        startNewNumber = true;
                    }
                }

                // Multiplication
                else if (key == '*') {
                    if (!currentInput.isEmpty()) {
                        firstNumber = Double.parseDouble(currentInput);
                        operator = "×";
                        startNewNumber = true;
                    }
                }

                // Division
                else if (key == '/') {
                    if (!currentInput.isEmpty()) {
                        firstNumber = Double.parseDouble(currentInput);
                        operator = "÷";
                        startNewNumber = true;
                    }
                }

                // Enter Key
                else if (e.getKeyCode() == KeyEvent.VK_ENTER) {

                    for (Component component : buttonPanel.getComponents()) {
                        if (component instanceof JButton) {
                            JButton button = (JButton) component;

                            if (button.getText().equals("=")) {
                                button.doClick();
                                break;
                            }
                        }
                    }
                }

                // Backspace
                else if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE) {
                    if (!currentInput.isEmpty() && !startNewNumber) {
                        currentInput = currentInput.substring(
                                0, currentInput.length() - 1
                        );
                    }

                    display.setText(
                            currentInput.isEmpty() ? "0" : currentInput
                    );
                }

                // Escape
                else if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    currentInput = "";
                    firstNumber = 0;
                    operator = "";
                    startNewNumber = false;
                    display.setText("0");
                }

                // Square Shortcut (S)
                else if (key == 's' || key == 'S') {

                    if (!currentInput.isEmpty()) {
                        double number = Double.parseDouble(currentInput);
                        double result = square(number);

                        currentInput = formatResult(result);
                        display.setText(currentInput);
                        historyArea.append(number + "² = " + result + "\n");

                        startNewNumber = true;
                    }
                }

                // Cube Shortcut (C)
                else if (key == 'c' || key == 'C') {

                    if (!currentInput.isEmpty()) {
                        double number = Double.parseDouble(currentInput);
                        double result = cube(number);

                        currentInput = formatResult(result);
                        display.setText(currentInput);
                        historyArea.append(number + "³ = " + result + "\n");

                        startNewNumber = true;
                    }
                }
            }
        });

        // Keyboard Focus
        frame.setFocusable(true);

        // Show Window
        frame.setVisible(true);
        frame.requestFocusInWindow();

    }
}
