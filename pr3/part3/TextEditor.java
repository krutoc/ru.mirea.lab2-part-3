package pr3.part3;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.io.IOException;
import java.nio.file.Files;
import javax.swing.*;

public class TextEditor {
    private final JFrame frame = new JFrame("Hello Swing");
    private final JTextArea text = new JTextArea(9, 36);

    private void show() {
        JMenuBar menuBar = new JMenuBar();
        JMenu file = new JMenu("Файл");
        JMenu edit = new JMenu("Правка");
        JMenu help = new JMenu("Справка");
        addItem(file, "Сохранить", this::save);
        addItem(file, "Выйти", frame::dispose);
        addItem(edit, "Копировать", text::copy);
        addItem(edit, "Вырезать", text::cut);
        addItem(edit, "Вставить", text::paste);
        addItem(help, "О программе", () -> JOptionPane.showMessageDialog(frame,
                "Текстовый редактор. Button 1 сохраняет текст, Button 2 выделяет его целиком."));
        menuBar.add(file);
        menuBar.add(edit);
        menuBar.add(help);
        frame.setJMenuBar(menuBar);

        JButton first = new JButton("Button 1");
        first.addActionListener(e -> save());
        JButton second = new JButton("Button 2");
        second.addActionListener(e -> {
            text.requestFocusInWindow();
            text.selectAll();
        });
        JPanel buttons = new JPanel(new GridLayout(1, 2, 8, 0));
        buttons.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));
        buttons.add(first);
        buttons.add(second);
        text.setLineWrap(true);
        text.setWrapStyleWord(true);
        frame.add(buttons, BorderLayout.NORTH);
        frame.add(new JScrollPane(text), BorderLayout.CENTER);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void addItem(JMenu menu, String title, Runnable action) {
        JMenuItem item = new JMenuItem(title);
        item.addActionListener(e -> action.run());
        menu.add(item);
    }

    private void save() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showSaveDialog(frame) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        var path = chooser.getSelectedFile().toPath();
        if (Files.exists(path) && JOptionPane.showConfirmDialog(frame, "Заменить файл?",
                "Сохранение", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            Files.writeString(path, text.getText());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Ошибка сохранения: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TextEditor().show());
    }
}
