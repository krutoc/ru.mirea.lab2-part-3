package pr3.part3;

import java.awt.BorderLayout;
import java.util.Map;
import javax.swing.*;

public class CountryMenu {
    private static void show() {
        String[] countries = {"Australia", "China", "England", "Russia"};
        Map<String, String> descriptions = Map.of(
                "Australia", "Столица Австралии — Канберра.",
                "China", "Столица Китая — Пекин.",
                "England", "Англия входит в состав Великобритании. Главный город — Лондон.",
                "Russia", "Столица России — Москва."
        );
        JComboBox<String> menu = new JComboBox<>(countries);
        JLabel information = new JLabel(descriptions.get(countries[0]));
        menu.addActionListener(e -> information.setText(descriptions.get(menu.getSelectedItem())));
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(menu, BorderLayout.NORTH);
        panel.add(information, BorderLayout.CENTER);
        JFrame frame = new JFrame("Hello Swing");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(panel);
        frame.setSize(560, 120);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CountryMenu::show);
    }
}
