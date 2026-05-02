package highsuit;

import java.util.List;

public class ReplayRound {

    private int roundNumber;
    private String playerName;
    private List<Card> initialHand;
    private String bonusSuit;
    private List<Card> finalHand;
    private int score;

    public ReplayRound(int roundNumber,
                       String playerName,
                       List<Card> initialHand,
                       String bonusSuit,
                       List<Card> finalHand,
                       int score) {

        this.roundNumber = roundNumber;
        this.playerName = playerName;
        this.initialHand = initialHand;
        this.bonusSuit = bonusSuit;
        this.finalHand = finalHand;
        this.score = score;
    }

    @Override
    public String toString() {
        return "Round " + roundNumber +
                " | Player: " + playerName +
                " | Initial: " + initialHand +
                " | Bonus Suit: " + bonusSuit +
                " | Final: " + finalHand +
                " | Score: " + score;
    }
}
