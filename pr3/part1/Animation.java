package pr3.part1;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import javax.swing.*;

public class Animation {
    private static final int WIDTH = 420;
    private static final int HEIGHT = 150;
    private static final int FRAME_COUNT = 24;

    private final ImageIcon[] frames = new ImageIcon[FRAME_COUNT];
    private int currentFrame;

    private void show() {
        for (int i = 0; i < frames.length; i++) {
            frames[i] = makeFrame(i);
        }
        JFrame frame = new JFrame("Покадровая анимация");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JLabel image = new JLabel(frames[0]);
        frame.add(image);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        Timer timer = new Timer(42, e -> {
            currentFrame = (currentFrame + 1) % frames.length;
            image.setIcon(frames[currentFrame]);
        });
        timer.start();
    }

    private ImageIcon makeFrame(int index) {
        BufferedImage image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(new Color(235, 243, 255));
        g.fillRect(0, 0, WIDTH, HEIGHT);
        g.setColor(new Color(141, 185, 136));
        g.fillRect(0, 116, WIDTH, HEIGHT - 116);
        double angle = 2 * Math.PI * index / FRAME_COUNT;
        int x = 190 + (int) (150 * Math.sin(angle));
        int y = 80 - (int) (54 * Math.abs(Math.sin(angle)));
        g.setColor(new Color(230, 96, 63));
        g.fillOval(x, y, 36, 36);
        g.dispose();
        return new ImageIcon(image);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Animation().show());
    }
}
