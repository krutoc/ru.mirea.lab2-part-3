package pr3.part1;

import java.awt.*;
import java.util.Random;
import javax.swing.*;

public class RandomShapes extends JPanel {
    private abstract static class Shape {
        protected final Color color;
        protected final int x;
        protected final int y;
        protected final int size;

        Shape(Color color, int x, int y, int size) {
            this.color = color;
            this.x = x;
            this.y = y;
            this.size = size;
        }

        abstract void draw(Graphics g);
    }

    private static class Circle extends Shape {
        Circle(Color color, int x, int y, int size) {
            super(color, x, y, size);
        }

        @Override
        void draw(Graphics g) {
            g.setColor(color);
            g.fillOval(x, y, size, size);
        }
    }

    private static class Rectangle extends Shape {
        Rectangle(Color color, int x, int y, int size) {
            super(color, x, y, size);
        }

        @Override
        void draw(Graphics g) {
            g.setColor(color);
            g.fillRect(x, y, size, size * 2 / 3);
        }
    }

    private final Shape[] shapes = new Shape[20];

    RandomShapes() {
        setPreferredSize(new Dimension(640, 400));
        setBackground(Color.WHITE);
        Random random = new Random();
        for (int i = 0; i < shapes.length; i++) {
            int size = 20 + random.nextInt(35);
            int x = 12 + (i % 5) * 126 + random.nextInt(55);
            int y = 12 + (i / 5) * 98 + random.nextInt(30);
            Color color = Color.getHSBColor(random.nextFloat(), 0.65f, 0.85f);
            if (random.nextBoolean()) {
                shapes[i] = new Circle(color, x, y, size);
            } else {
                shapes[i] = new Rectangle(color, x, y, size);
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Shape shape : shapes) {
            shape.draw(g);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("20 фигур");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new RandomShapes());
            frame.setResizable(false);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
