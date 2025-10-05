package com.game.main;

import java.awt.Graphics;

public class Card extends GameObject {
	public Card(int value, String suit, ID id) {
		super(value, suit, id);
	}

	public Card() {
		super();
	}

	public void tick() {
	}

	public void render(Graphics g) {
		// g.setColor(Color.RED);
		// g.fillRect(x,y,32,32);
		g.drawImage(image, x, y, null);
	}

}
