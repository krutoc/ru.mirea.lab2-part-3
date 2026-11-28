package pr3.part1;

import java.awt.GridLayout;
import javax.swing.*;

public class MatchScore {
    private int milan;
    private int madrid;
    private final JLabel result = new JLabel("Result: 0 X 0");
    private final JLabel lastScorer = new JLabel("Last Scorer: N/A");
    private final JLabel winner = new JLabel("Winner: DRAW");

    private void show() {
        JFrame frame = new JFrame("Match Score");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel = new JPanel(new GridLayout(0, 1, 6, 6));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        JButton milanButton = new JButton("AC Milan");
        JButton madridButton = new JButton("Real Madrid");
        milanButton.addActionListener(e -> {
            milan++;
            update("AC Milan");
        });
        madridButton.addActionListener(e -> {
            madrid++;
            update("Real Madrid");
        });
        panel.add(milanButton);
        panel.add(madridButton);
        panel.add(result);
        panel.add(lastScorer);
        panel.add(winner);
        frame.add(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void update(String team) {
        result.setText("Result: " + milan + " X " + madrid);
        lastScorer.setText("Last Scorer: " + team);
        String leader = "DRAW";
        if (milan > madrid) {
            leader = "AC Milan";
        } else if (madrid > milan) {
            leader = "Real Madrid";
        }
        winner.setText("Winner: " + leader);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MatchScore().show());
    }
}
