package Interface;

import javax.swing.*;
import java.awt.*;



public class GameMain extends JPanel {

    private Card card = new Card();
    private DiceSide dice = new DiceSide();

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        card.draw(g2, 50, 50, 120);
        dice.draw(g2, 250, 100, 120);
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("Assignment 2");
        GameMain panel = new GameMain();

        frame.add(panel);
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        panel.setBackground(new Color(2, 88, 32));
    }
}
