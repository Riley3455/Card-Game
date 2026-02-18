package Interface;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;


public class Card implements Drawable {

    public enum Rank {
        TWO, THREE, FOUR, FIVE, SIX, SEVEN,
        EIGHT, NINE, TEN, JACK, QUEEN, KING, ACE
    }

    public enum Suit {
        HEARTS, DIAMONDS, CLUBS, SPADES
    }

    private Rank rank;
    private Suit suit;
    private static final Random rand = new Random();

    private static final Map<Rank, Integer> rankValues = new HashMap<>();

    static {
        rankValues.put(Rank.TWO, 2);
        rankValues.put(Rank.THREE, 3);
        rankValues.put(Rank.FOUR, 4);
        rankValues.put(Rank.FIVE, 5);
        rankValues.put(Rank.SIX, 6);
        rankValues.put(Rank.SEVEN, 7);
        rankValues.put(Rank.EIGHT, 8);
        rankValues.put(Rank.NINE, 9);
        rankValues.put(Rank.TEN, 10);
        rankValues.put(Rank.JACK, 11);
        rankValues.put(Rank.QUEEN, 12);
        rankValues.put(Rank.KING, 13);
        rankValues.put(Rank.ACE, 14);
    }

    public Card() {
        randomize();
    }

    public void randomize() {
        Rank[] ranks = Rank.values();
        Suit[] suits = Suit.values();
        rank = ranks[rand.nextInt(ranks.length)];
        suit = suits[rand.nextInt(suits.length)];
    }

    @Override
    public void draw(Graphics2D g, int x, int y, int size) {

        int width = size;
        int height = (int)(size * 1.4);

        g.setColor(Color.WHITE);
        g.fillRoundRect(x, y, width, height, 20, 20);

        g.setColor(Color.BLACK);
        g.drawRoundRect(x, y, width, height, 20, 20);


        if (suit == Suit.HEARTS || suit == Suit.DIAMONDS) {
            g.setColor(Color.RED);
        } else {
            g.setColor(Color.BLACK);
        }

        // Draw rank text (top-left corner)
        g.setFont(new Font("Arial", Font.BOLD, size / 5));
        g.drawString(getRankSymbol(), x + 10, y + 20);

        // Draw suit symbol (center)
        g.setFont(new Font("Arial", Font.BOLD, size / 2));
        g.drawString(getSuitSymbol(), x + width / 3, y + height / 2);
    }

    private String getRankSymbol() {
        switch (rank) {
            case JACK: return "J";
            case QUEEN: return "Q";
            case KING: return "K";
            case ACE: return "A";
            case TEN: return "10";
            default:
                return String.valueOf(rankValues.get(rank));
        }
    }

    private String getSuitSymbol() {
        switch (suit) {
            case HEARTS: return "♥";
            case DIAMONDS: return "♦";
            case CLUBS: return "♣";
            case SPADES: return "♠";
            default: return "";
        }
    }

}
