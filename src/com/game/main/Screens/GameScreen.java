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
	Card card;
	Hand playerHand = new Hand(ID.Player);
	Hand dealerHand = new Hand(ID.Dealer);
	WinningConditions winner;

	public GameScreen(Game game, Handler handler) {
		hitButton = new MyButton("Hit", Constants.BUTTON_WIDTH, Constants.BUTTON_HEIGHT);
		hitButton.addPadding(100, 0, 100, 0);

		standButton = new MyButton("Stand", Constants.BUTTON_WIDTH, Constants.BUTTON_HEIGHT);
		standButton.addPadding(100, 0, 0, 100);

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
			//immediately stop if player busted
			if (playerHand.isBust()) {
				winner = WinningConditions.dealerWins;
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
			game.setScreen(new EndScreen(game, handler, winner));
		});
	}

	@Override
	public void render(Game game, Graphics g, Handler handler) {
		hitButton.render(g, Color.green);
		standButton.render(g, Color.red);
		handler.render(g);
	}

}
