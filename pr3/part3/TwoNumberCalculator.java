package pr3.part3;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class TwoNumberCalculator {
    private static void show() {
        JFrame frame = new JFrame("Калькулятор двух чисел");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JTextField left = new JTextField(12);
        JTextField right = new JTextField(12);
        panel.add(new JLabel("Первое число"));
        panel.add(left);
        panel.add(new JLabel("Второе число"));
        panel.add(right);

        ActionListener listener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String result = Arithmetic.calculate(left.getText(), right.getText(),
                            e.getActionCommand());
                    JOptionPane.showMessageDialog(frame, "Результат: " + result);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Введи два числа.");
                } catch (ArithmeticException ex) {
                    JOptionPane.showMessageDialog(frame, "Деление на ноль.");
                }
            }
        };
        for (String operation : new String[]{"+", "-", "*", "/"}) {
            JButton button = new JButton(operation);
            button.addActionListener(listener);
            panel.add(button);
        }
        frame.add(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TwoNumberCalculator::show);
    }
}
