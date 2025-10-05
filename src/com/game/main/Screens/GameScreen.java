package com.game.main.Screens;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import com.game.main.Card;
import com.game.main.Game;
import com.game.main.Handler;
import com.game.main.ID;
import com.game.main.Screen;

import utils.Constants;
import utils.Coordinates;
import utils.Label;
import utils.MyButton;

public class GameScreen implements Screen {
	MyButton hitButton;
	MyButton standButton;
	MyButton tryAgainButton;
	Label scoreLabel;
	Card card;
	private int playerScore = 0;
	private int dealerScore = 0;

	public GameScreen(Game game, Handler handler) {
		hitButton = new MyButton("Hit", Constants.BUTTON_WIDTH, Constants.BUTTON_HEIGHT);
		hitButton.addPadding(100, 0, 100, 0);

		standButton = new MyButton("Stand", Constants.BUTTON_WIDTH, Constants.BUTTON_HEIGHT);
		standButton.addPadding(100, 0, 0, 100);

		tryAgainButton = new MyButton("Try Again", Constants.BUTTON_WIDTH, Constants.BUTTON_HEIGHT);
		tryAgainButton.addPadding(100, 0, 0, 0);

		scoreLabel = new Label("Bust", 600, 0, 30);

		handleClick(game, handler);
	}

	@Override
	public void tick() {
		// TODO Auto-generated method stub

	}

	@Override
	public void handleClick(Game game, Handler handler) {
		game.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				hitButton.handleClick(e.getX(), e.getY());
			}
		});

		hitButton.setOnClick(() -> {
			card = handler.pickCard(ID.Player);
			playerScore += card.getValue();
			handler.addObject(card);
		});

		game.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				standButton.handleClick(e.getX(), e.getY());
			}
		});

		standButton.setOnClick(() -> {
			card = handler.pickCard(ID.Dealer);
			handler.addObject(card);
		});

		game.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				tryAgainButton.handleClick(e.getX(), e.getY());
			}
		});

		tryAgainButton.setOnClick(() -> {
			game.setScreen(new InitialScreen(game, handler));
		});

	}

	@Override
	public void render(Game game, Graphics g, Handler handler) {

		if (playerScore > 21) {
			tryAgainButton.render(g, Color.green);

			scoreLabel.center(g, Coordinates.WIDTH, Coordinates.HEIGHT);
			scoreLabel.render(g);
		} else {
			hitButton.render(g, Color.green);
			standButton.render(g, Color.red);
		}

		handler.render(g);

	}

}
