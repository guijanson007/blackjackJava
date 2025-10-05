package com.game.main.Screens;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import com.game.main.Game;
import com.game.main.Handler;
import com.game.main.Screen;

import utils.Constants;
import utils.Coordinates;
import utils.Label;
import utils.MyButton;

public class InitialScreen implements Screen {

	MyButton startButton;
	Label startLabel;
	Game game;

	public InitialScreen(Game game, Handler handler) {
		startButton = new MyButton("Start", Constants.BUTTON_WIDTH, Constants.BUTTON_HEIGHT);
		startButton.addPadding(100, 0, 0, 0);
		startLabel = new Label("Welcome!", 0, 0, 35);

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
				startButton.handleClick(e.getX(), e.getY());
			}
		});

		startButton.setOnClick(() -> {
			game.setScreen(new GameScreen(game, handler));
		});
	}

	@Override
	public void render(Graphics g, Handler handler) {
		startButton.render(g, Color.green);
		startLabel.center(g, Coordinates.WIDTH, Coordinates.HEIGHT);
		startLabel.render(g);

		handler.render(g);
	}
}
