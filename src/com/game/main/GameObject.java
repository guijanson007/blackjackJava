package com.game.main;
import utils.ImagePanel;
import java.awt.*;
import java.nio.file.Path;

public abstract class GameObject {
    protected int  x, y, value;
    protected String suit;
    protected ImagePanel image = new ImagePanel();
    protected ID id;

    public GameObject(int x, int y, int value, String suit, ID id) {
    	this.x = x;
    	this.y = y;
    	this.value = value;
    	this.suit = suit;
        this.id = id;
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
    	this.image.initialize(String.valueOf(filepath.toAbsolutePath()));
    }
    
    public ImagePanel getImage() {
    	return this.image;
    }

    public abstract void tick();
    public abstract void render(Graphics g);
}
