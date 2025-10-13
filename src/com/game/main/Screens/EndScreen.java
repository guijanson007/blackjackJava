package com.game.main.Screens;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import com.game.main.Game;
import com.game.main.Handler;
import com.game.main.WinningConditions;
import utils.Constants;
import utils.Coordinates;
import utils.Label;
import utils.MyButton;

public class EndScreen implements Screen {
	MyButton tryAgainButton;
	Label dealerWinsLabel;
	Label playerWinsLabel;
	WinningConditions winner;

	public EndScreen(Game game, Handler handler, WinningConditions winner) {
		tryAgainButton = new MyButton("Try Again", Constants.BUTTON_WIDTH, Constants.BUTTON_HEIGHT);
		tryAgainButton.addPadding(100, 0, 0, 0);

		dealerWinsLabel = new Label("Dealer Wins!", 600, 0, 35);
		playerWinsLabel = new Label("Player Wins!", 600, 0, 35);

		this.winner = winner;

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
				tryAgainButton.handleClick(e.getX(), e.getY());
			}
		});

		tryAgainButton.setOnClick(game::restart);

	}

	@Override
	public void render(Game game, Graphics g, Handler handler) {
		tryAgainButton.render(g, Color.green);

		if (winner == WinningConditions.dealerWins) {
			dealerWinsLabel.center(g, Coordinates.WIDTH, Coordinates.HEIGHT);
			dealerWinsLabel.render(g);
		}
		else {
			playerWinsLabel.center(g, Coordinates.WIDTH, Coordinates.HEIGHT);
			playerWinsLabel.render(g);
		}
	}

}
