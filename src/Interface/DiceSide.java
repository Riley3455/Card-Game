package Interface;

import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class DiceSide implements Drawable {

    public enum Face {
        TWO, FOUR, SIX, EIGHT, TWELVE, TWENTY, ONE_HUNDRED
    }

    private Face face;
    private static final Random rand = new Random();

    private static final Map<Face, Integer> values = new HashMap<>();

    static {
        values.put(Face.TWO, 2);
        values.put(Face.FOUR, 4);
        values.put(Face.SIX, 6);
        values.put(Face.EIGHT, 8);
        values.put(Face.TWELVE, 12);
        values.put(Face.TWENTY, 20);
        values.put(Face.ONE_HUNDRED, 100);
    }

    public DiceSide() {
        randomize();
    }

    public void randomize() {
        Face[] faces = Face.values();
        face = faces[rand.nextInt(faces.length)];
    }

    @Override
    public void draw(Graphics2D g, int x, int y, int size) {

        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        int value = values.get(face);

        // Gradient fill
        GradientPaint gradient = new GradientPaint(
                x, y, new Color(70,130,255),
                x + size, y + size, new Color(0,70,200)
        );
        g.setPaint(gradient);

        Shape shape = getShape(value, x, y, size);
        g.fill(shape);

        // Outline
        g.setColor(Color.BLACK);
        g.setStroke(new BasicStroke(3));
        g.draw(shape);

        // Draw number
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, size / 3));

        FontMetrics fm = g.getFontMetrics();
        String text = String.valueOf(value);

        int textX = x + (size - fm.stringWidth(text)) / 2;
        int textY = y + (size + fm.getAscent()) / 2 - 5;

        g.drawString(text, textX, textY);
    }

    private Shape getShape(int value, int x, int y, int size) {

        switch (value) {
            case 2:
            case 100:
                return new Ellipse2D.Double(x, y, size, size);

            case 4:
            case 8:
            case 20:
                return createPolygon(x, y, size, 3);

            case 6:
                return new Rectangle(x, y, size, size);

            case 12:
                return createPolygon(x, y, size, 5);

            default:
                return new Rectangle(x, y, size, size);
        }
    }

    private Shape createPolygon(int x, int y, int size, int sides) {

        int[] xs = new int[sides];
        int[] ys = new int[sides];

        double angleStep = 2 * Math.PI / sides;
        int radius = size / 2;
        int centerX = x + radius;
        int centerY = y + radius;

        for (int i = 0; i < sides; i++) {
            xs[i] = centerX + (int)(radius * Math.cos(i * angleStep - Math.PI / 2));
            ys[i] = centerY + (int)(radius * Math.sin(i * angleStep - Math.PI / 2));
        }

        return new Polygon(xs, ys, sides);
    }
}
