package com.game.main;

import java.util.ArrayList;

public class Hand {
    private ID id;
    private ArrayList<GameObject> cards;
    private int totalValue;

    public Hand(ID id) {
        this.id = id;
        this.cards = new ArrayList<>();
        totalValue = 0;
    }

    public int getValue() {
        return totalValue;
    }

    public void addCard(GameObject card) {
        cards.add(card);
        totalValue += card.getValue();
    }

    public boolean isSoft () {
        for (GameObject card : cards) {
            if (card.getValue() == 1) {
                return true;
            }
        }
        return false;
    }

    public boolean isBust() {
        return this.getValue() > 21;
    }
}
