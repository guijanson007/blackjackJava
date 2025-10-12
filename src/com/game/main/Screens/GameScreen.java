package com.game.main.Screens;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import com.game.main.*;

import utils.Constants;
import utils.Coordinates;
import utils.Label;
import utils.MyButton;

public class GameScreen implements Screen {
	MyButton hitButton;
	MyButton standButton;
	MyButton tryAgainButton;
	Label dealerWinsLabel;
	Label playerWinsLabel;
	Card card;
	Hand playerHand = new Hand(ID.Player);
	Hand dealerHand = new Hand(ID.Dealer);
	WinningConditions winner;

	public GameScreen(Game game, Handler handler) {
		hitButton = new MyButton("Hit", Constants.BUTTON_WIDTH, Constants.BUTTON_HEIGHT);
		hitButton.addPadding(100, 0, 100, 0);

		standButton = new MyButton("Stand", Constants.BUTTON_WIDTH, Constants.BUTTON_HEIGHT);
		standButton.addPadding(100, 0, 0, 100);

		tryAgainButton = new MyButton("Try Again", Constants.BUTTON_WIDTH, Constants.BUTTON_HEIGHT);
		tryAgainButton.addPadding(100, 0, 0, 0);

		dealerWinsLabel = new Label("Dealer Wins!", 600, 0, 35);
		playerWinsLabel = new Label("Player Wins!", 600, 0, 35);

		handleClick(game, handler);
	}

	@Override
	public void tick() {
		// TODO Auto-generated method stub

	}

	@Override
	public void handleClick(Game game, Handler handler) {
		// Prevent multiple listener stacking
		game.clearAllListeners();

		game.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				hitButton.handleClick(e.getX(), e.getY());
			}
		});

		hitButton.setOnClick(() -> {
			handler.playerTurn(playerHand);
			System.out.println("Player score: " + playerHand.getValue());
		});

		game.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				standButton.handleClick(e.getX(), e.getY());
			}
		});

		standButton.setOnClick(() -> {
			if (playerHand.isBust()) {
				winner = WinningConditions.dealerWins;
				return;
			}

			handler.dealerTurn(dealerHand);
			System.out.println("Dealer score: " + dealerHand.getValue());

			if (handler.determineWinner(playerHand, dealerHand) ==  WinningConditions.playerWins) {
				winner = WinningConditions.playerWins;
				System.out.println("Player wins!");
			}
			else {
				winner = WinningConditions.dealerWins;
				System.out.println("Dealer wins!");
			}

		});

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

		if (winner == WinningConditions.dealerWins) {
			tryAgainButton.render(g, Color.green);
			dealerWinsLabel.center(g, Coordinates.WIDTH, Coordinates.HEIGHT);
			dealerWinsLabel.render(g);
		}else if (winner == WinningConditions.playerWins) {
			tryAgainButton.render(g, Color.green);
			playerWinsLabel.render(g);
		}
		//no winners
		else {
			hitButton.render(g, Color.green);
			standButton.render(g, Color.red);
		}

		handler.render(g);
	}

}
