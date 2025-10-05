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
	Label scoreLabel;
	Card card;

	public GameScreen(Game game, Handler handler) {
		hitButton = new MyButton("Hit", Constants.BUTTON_WIDTH, Constants.BUTTON_HEIGHT);
		hitButton.addPadding(100, 0, 100, 0);

		standButton = new MyButton("Stand", Constants.BUTTON_WIDTH, Constants.BUTTON_HEIGHT);
		standButton.addPadding(100, 0, 0, 100);

		scoreLabel = new Label("Score", 600, 0, 0);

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

	}

	@Override
	public void render(Graphics g, Handler handler) {
		hitButton.render(g, Color.green);
		standButton.render(g, Color.red);

		scoreLabel.center(g, Coordinates.WIDTH, Coordinates.HEIGHT);
		scoreLabel.render(g);

		handler.render(g);

	}

}
