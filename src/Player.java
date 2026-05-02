package highsuit;

import java.util.*;

public class Player {

    private String name;
    private ArrayList<Card> hand = new ArrayList<>();
    private int totalScore;

    public Player(String name) {
        this.name = name;
    }

    public void addCard(Card c) {
        hand.add(c);
    }

    public void clearHand() {
        hand.clear();
    }

    public ArrayList<Card> getHand() {
        return hand;
    }

    public String getName() {
        return name;
    }

    public int getTotalScore() {
        return totalScore;
    }

    public void addToScore(int score) {
        totalScore += score;
    }
    private void printHandWithIndexes() {
    System.out.println("Your hand:");
    for (int i = 0; i < hand.size(); i++) {
        System.out.println(i + ": " + hand.get(i));
    }
}
private Map<String, Integer> getSuitTotals() {
    HashMap<String, Integer> suitTotals = new HashMap<>();
    for (Card c : hand) {
        suitTotals.put(c.getSuit(), suitTotals.getOrDefault(c.getSuit(), 0) + c.getValue());
    }
    return suitTotals;
}

public int getMaxSuitScore() {
    Map<String, Integer> totals = getSuitTotals();
    int max = 0;
    for (int v : totals.values()) {
        if (v > max) max = v;
    }
    return max;
}


public String chooseBonusSuit(Scanner scanner) {

    // Show maximum achievable score from a single suit (based on current hand)
    int maxSuit = getMaxSuitScore();
    System.out.println("Maximum achievable score from a single suit (current hand): " + maxSuit);

    // Computer chooses best suit automatically
    if (name.equalsIgnoreCase("Computer")) {
        String best = bestSuit();
        System.out.println("Computer selects bonus suit: " + best);
        return best;
    }

    // Human chooses with validation
    while (true) {
        System.out.print("Select bonus suit (Clubs, Diamonds, Hearts, Spades): ");
        String input = scanner.nextLine().trim();

        if (input.equalsIgnoreCase("Clubs")) return "Clubs";
        if (input.equalsIgnoreCase("Diamonds")) return "Diamonds";
        if (input.equalsIgnoreCase("Hearts")) return "Hearts";
        if (input.equalsIgnoreCase("Spades")) return "Spades";

        System.out.println("Invalid suit. Please type Clubs, Diamonds, Hearts, or Spades.");
    }
}


    public void replaceCards(Deck deck, Scanner scanner) {

    if (name.equalsIgnoreCase("Computer")) {
        computerReplace(deck);
        return;
    }

    printHandWithIndexes();

    int count;
    while (true) {
        System.out.print("How many cards to replace (0–4): ");
        if (scanner.hasNextInt()) {
            count = scanner.nextInt();
            if (count >= 0 && count <= 4) {
                break;
            }
        }
        System.out.println("Invalid input. Enter a number between 0 and 4.");
        scanner.nextLine();
    }

    HashSet<Integer> usedIndexes = new HashSet<>();

    for (int i = 0; i < count; i++) {
        int idx;

        while (true) {
            System.out.print("Index to replace (0–4): ");
            if (scanner.hasNextInt()) {
                idx = scanner.nextInt();
                if (idx >= 0 && idx < hand.size() && !usedIndexes.contains(idx)) {
                    break;
                }
            }
            System.out.println("Invalid index or already replaced. Try again.");
            scanner.nextLine();
        }

        usedIndexes.add(idx);
        hand.set(idx, deck.dealCard());
    }

    scanner.nextLine(); // clear buffer
}


    public int calculateScore(String bonusSuit) {

    HashMap<String, Integer> suitScores = new HashMap<>();

    for (Card c : hand) {
        suitScores.put(c.getSuit(),
                suitScores.getOrDefault(c.getSuit(), 0) + c.getValue());
    }

    int maxSuitScore = Collections.max(suitScores.values());
    int bonusSuitScore = suitScores.getOrDefault(bonusSuit, 0);

    if (bonusSuitScore == maxSuitScore) {
        System.out.println("Highest scoring suit matches bonus suit (" + bonusSuit + ")");
        System.out.println("Bonus applied: +5 points");
        return maxSuitScore + 5;
    }

    System.out.println("Highest scoring suit does NOT match bonus suit");
    return maxSuitScore;
}


    private String bestSuit() {
        HashMap<String, Integer> suitScores = new HashMap<>();

        for (Card c : hand) {
            suitScores.put(c.getSuit(),
                    suitScores.getOrDefault(c.getSuit(), 0) + c.getValue());
        }

        return Collections.max(suitScores.entrySet(),
                Map.Entry.comparingByValue()).getKey();
    }

    private void computerReplace(Deck deck) {
        String targetSuit = bestSuit();

        for (int i = 0; i < hand.size(); i++) {
            if (!hand.get(i).getSuit().equals(targetSuit)) {
                hand.set(i, deck.dealCard());
            }
        }
    }
}
