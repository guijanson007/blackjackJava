package com.game.main;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

import javax.imageio.ImageIO;

public abstract class GameObject {
	protected int x, y, value;
	protected String suit;
	protected BufferedImage image;
	protected ID id;

	public GameObject(int value, String suit, ID id) {
		this.value = value;
		this.suit = suit;
		this.id = id;
	}

	public GameObject() {
	}

	public void setX(int x) {
		this.x = x;
	}

	public void setY(int y) {
		this.y = y;
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public void setID(ID id) {
		this.id = id;
	}

	public ID getID() {
		return id;
	}

	public void setImage(Path filepath) {
		try {
			image = ImageIO.read(new File(String.valueOf(filepath.toAbsolutePath())));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public BufferedImage getImage() {
		return this.image;
	}

	public int getValue() {
		return this.value;
	}

	public void setValue(int value) {this.value = value;}

	public String getSuit() {
		return this.suit;
	}

	public abstract void tick();

	public abstract void render(Graphics g);

	public boolean isAce() {
		return this.value == 1;
	}
}
