package com.game.main;

import java.awt.Graphics;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Random;

import utils.Constants;

public class Handler {
	LinkedList<GameObject> gameObjects = new LinkedList<GameObject>();
	private HashMap<Card, Integer> drawnCards = new HashMap<>();
	private final Random rand = new Random();

	private int playerPosX = 10;
	private int playerPosY = 0;
	private int dealerPosX = 10;
	private int dealerPosY = 150;

	public void tick() {
		for (int i = 0; i < gameObjects.size(); i++) {
			GameObject tempObject = gameObjects.get(i);
			tempObject.tick();
		}
	}

	public void render(Graphics g) {
		for (int i = 0; i < gameObjects.size(); i++) {
			GameObject tempObject = gameObjects.get(i);
			tempObject.render(g);
		}
	}

	public void addObject(GameObject object) {
		gameObjects.add(object);
	}

	public void removeObject(GameObject object) {
		gameObjects.remove(object);
	}

	public Card pickCard(ID id) {
		boolean isCardValid = false;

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

			Card card = new Card(cardValue, cardSuit, id);
			card.setImage(path);

			if (drawnCards.containsKey(card)) {
				isCardValid = false;
			} else {
				drawnCards.put(card, cardValue);
				if (id == ID.Player) {
					card.setX(playerPosX);
					card.setY(playerPosY);
					playerPosX += 85;
				} else {
					card.setX(dealerPosX);
					card.setY(dealerPosY);
					dealerPosX += 85;
				}

				return card;
			}
		}
		return null;
	}
}
