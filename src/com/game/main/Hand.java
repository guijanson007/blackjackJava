package com.game.main;

import java.util.ArrayList;

public class Hand {
    private ID id;
    private ArrayList<GameObject> cards;

    public Hand(ID id) {
        this.id = id;
        this.cards = new ArrayList<>();
    }

    public void addCard(GameObject card) {
        cards.add(card);
    }

    public int getValue() {
        int total = 0;
        int aceCount = 0;

        for (GameObject card : cards) {
            int value = card.getValue();
            if (card.isAce()) {
                aceCount++;
                value = 11;
            }
            total += value;
        }

        // If total > 21, reduce some Aces from 11 to 1 until safe or no Aces left
        while (total > 21 && aceCount > 0) {
            total -= 10;
            aceCount--;
        }

        return total;
    }

    public boolean isSoft() {
        int total = 0;
        int aceCount = 0;

        for (GameObject card : cards) {
            int value = card.getValue();
            if (card.isAce()) {
                aceCount++;
                value = 11;
            }
            total += value;
        }
        return aceCount > 0 && total <= 21;
    }

    public boolean isBust() {
        return getValue() > 21;
    }

    public ArrayList<GameObject> getCards() {
        return cards;
    }
}
