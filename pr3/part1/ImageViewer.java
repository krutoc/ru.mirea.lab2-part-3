package pr3.part1;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Path;
import javax.imageio.ImageIO;
import javax.swing.*;

public class ImageViewer {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Запуск: java -cp out ImageViewer <путь к изображению>");
            return;
        }
        try {
            BufferedImage image = ImageIO.read(Path.of(args[0]).toFile());
            if (image == null) {
                System.err.println("Формат изображения не поддерживается.");
                return;
            }
            SwingUtilities.invokeLater(() -> {
                JFrame frame = new JFrame("Просмотр изображения");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.add(new JScrollPane(new JLabel(new ImageIcon(image))));
                frame.setSize(Math.min(900, image.getWidth() + 40),
                        Math.min(650, image.getHeight() + 70));
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
            });
        } catch (IOException | RuntimeException e) {
            System.err.println("Не удалось открыть изображение: " + e.getMessage());
        }
    }
}
