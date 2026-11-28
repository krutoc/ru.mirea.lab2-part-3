package pr3.part3;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;

public class KeypadCalculator {
    private final JTextField display = new JTextField("0", 20);
    private String left;
    private String operation;
    private boolean replace = true;

    private void show() {
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        JPanel keys = new JPanel(new GridLayout(4, 4, 8, 8));
        for (String key : "7 8 9 / 4 5 6 * 1 2 3 - 0 . = +".split(" ")) {
            JButton button = new JButton(key);
            button.addActionListener(e -> press(key));
            keys.add(button);
        }
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(display, BorderLayout.NORTH);
        panel.add(keys, BorderLayout.CENTER);
        panel.add(new JLabel("Simple Calculator", JLabel.CENTER), BorderLayout.SOUTH);
        JFrame frame = new JFrame("Simple Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void press(String key) {
        switch (key) {
            case "+", "-", "*", "/", "=" -> compute(key);
            default -> type(key);
        }
    }

    private void type(String key) {
        String current = replace ? "0" : display.getText();
        if (!key.equals(".") || !current.contains(".")) {
            display.setText(current.equals("0") && !key.equals(".") ? key : current + key);
        }
        replace = false;
    }

    private void compute(String key) {
        if (display.getText().equals("Ошибка")) {
            return;
        }
        if (operation != null && !replace) {
            try {
                display.setText(Arithmetic.calculate(left, display.getText(), operation));
            } catch (ArithmeticException ex) {
                display.setText("Ошибка");
                operation = null;
                replace = true;
                return;
            }
        }
        left = display.getText();
        operation = key.equals("=") ? null : key;
        replace = true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KeypadCalculator().show());
    }
}
