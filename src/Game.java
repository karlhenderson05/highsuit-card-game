package highsuit;

import java.util.*;

public class Game {

    private Deck deck;
    private Player[] players;
    private int rounds;
    private Scanner scanner = new Scanner(System.in);

    // Replay storage (stores round snapshots)
    private ArrayList<ReplayRound> replayLog = new ArrayList<>();

    // High score table (top 5 scores across games in the same run)
    private static ArrayList<HighScoreEntry> highScores = new ArrayList<>();

    public void start() {
        setupGame();
        playGame();
        showResults();

        updateHighScores();
        showHighScores();

        showReplay();
    }

    private void setupGame() {
        System.out.println("Welcome to HighSuit!");

        int numPlayers;
        while (true) {
            System.out.print("Number of players (1 or 2): ");
            if (scanner.hasNextInt()) {
                numPlayers = scanner.nextInt();
                if (numPlayers == 1 || numPlayers == 2) {
                    break;
                }
            }
            System.out.println("Invalid input. Enter 1 or 2.");
            scanner.nextLine();
        }
        scanner.nextLine(); // clear buffer

        players = new Player[numPlayers];
        for (int i = 0; i < numPlayers; i++) {
            System.out.print("Enter player name: ");
            players[i] = new Player(scanner.nextLine());
        }

        while (true) {
            System.out.print("Number of rounds (1–3): ");
            if (scanner.hasNextInt()) {
                rounds = scanner.nextInt();
                if (rounds >= 1 && rounds <= 3) {
                    break;
                }
            }
            System.out.println("Invalid input. Enter a number from 1 to 3.");
            scanner.nextLine();
        }
        scanner.nextLine(); // clear buffer
    }

    private void playGame() {
        for (int r = 1; r <= rounds; r++) {
            System.out.println("\n--- Round " + r + " ---");

            deck = new Deck();

            for (Player p : players) {
                p.clearHand();
                dealHand(p);
                playTurn(p, r);
            }
        }
    }

    private void dealHand(Player p) {
        for (int i = 0; i < 5; i++) {
            p.addCard(deck.dealCard());
        }
    }

    private void playTurn(Player p, int roundNumber) {
        System.out.println("\n" + p.getName() + "'s turn");

        // Snapshot initial hand for replay
        ArrayList<Card> initialHand = new ArrayList<>(p.getHand());
        System.out.println("Initial hand:");
        printHandVertically(initialHand);


        String bonusSuit = p.chooseBonusSuit(scanner);
        p.replaceCards(deck, scanner);

        // Snapshot final hand for replay
        ArrayList<Card> finalHand = new ArrayList<>(p.getHand());

        int score = p.calculateScore(bonusSuit);
        p.addToScore(score);

        
        System.out.println("Final hand:");
        printHandVertically(finalHand);

        System.out.println("Final score for this hand: " + score);


        // Store replay record
        replayLog.add(new ReplayRound(
                roundNumber,
                p.getName(),
                initialHand,
                bonusSuit,
                finalHand,
                score
        ));
    }

    private void showResults() {
        Arrays.sort(players, Comparator.comparingInt(Player::getTotalScore).reversed());

        System.out.println("\n=== Final Results ===");
        for (Player p : players) {
            System.out.println(p.getName() + ": " + p.getTotalScore());
        }
    }
    private void printHandVertically(List<Card> hand) {
    for (int i = 0; i < hand.size(); i++) {
        System.out.println(i + ": " + hand.get(i));
    }
}


    // -------- High Scores --------

    private void updateHighScores() {
        for (Player p : players) {
            highScores.add(new HighScoreEntry(p.getName(), p.getTotalScore()));
        }

        highScores.sort((a, b) -> b.getScore() - a.getScore());

        if (highScores.size() > 5) {
            highScores = new ArrayList<>(highScores.subList(0, 5));
        }
    }

    private void showHighScores() {
        System.out.println("\n=== HIGH SCORE TABLE (Top 5) ===");
        if (highScores.isEmpty()) {
            System.out.println("No high scores yet.");
            return;
        }

        int rank = 1;
        for (HighScoreEntry entry : highScores) {
            System.out.println(rank + ". " + entry);
            rank++;
        }
    }

    // -------- Replay --------

    private void showReplay() {
        System.out.println("\n=== GAME REPLAY ===");
        if (replayLog.isEmpty()) {
            System.out.println("No replay data recorded.");
            return;
        }

        for (ReplayRound r : replayLog) {
            System.out.println(r);
        }
    }
}
