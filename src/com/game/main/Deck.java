package com.game.main;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.Random;

import utils.Constants;

public class Deck {
	private final Random rand = new Random();
	private Map<Card, Integer> drawnCards;
	boolean isCardValid;

	public Card pickCard() {
		while (!isCardValid) {
			isCardValid = true;

			int cardValue = rand.nextInt(Constants.LOWEST_VALUE, Constants.HIGHEST_VALUE + 1);
			String cardSuit = Constants.SUITS[rand.nextInt(0, Constants.SUITS.length)];
			String aux;
			Path path;
			switch (cardValue) {
			case 1:
				aux = "ace_%s_white.png";
				aux = String.format(aux, cardSuit);
				path = Paths.get("assets", "cards", aux);
				break;
			case 11:
				aux = "jack_%s_white.png";
				aux = String.format(aux, cardSuit);
				path = Paths.get("assets", "cards", aux);
				break;
			case 12:
				aux = "queen_%s_white.png";
				aux = String.format(aux, cardSuit);
				path = Paths.get("assets", "cards", aux);
				break;
			case 13:
				aux = "king_%s_white.png";
				aux = String.format(aux, cardSuit);
				path = Paths.get("assets", "cards", aux);
				break;
			default:
				aux = "%d_%s_white.png";
				aux = String.format(aux, cardValue, cardSuit);
				path = Paths.get("assets", "cards", aux);
			}

			Card card = new Card(cardValue, cardSuit, ID.Player);
			card.setImage(path);

			if (drawnCards.containsKey(card)) {
				isCardValid = false;
			} else {
				drawnCards.put(card, cardValue);
				return card;
			}
		}
		return null;
	}

	public Card blankCard() {
		Path path = Paths.get("assets", "cards", "back_black_basic.png");
		path = path.toAbsolutePath();

		Card blankCard = new Card();
		blankCard.setImage(path);
		return blankCard;
	}
}