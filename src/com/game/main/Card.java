package com.game.main;

import java.awt.*;
import java.nio.file.Path;

import utils.ImagePanel;

public class Card extends GameObject {
    public Card(int x, int y, int value, String suit, ID id) {
        super(x, y, value, suit, id);
    }

    public void tick() {}

    public void render(Graphics g) {
        g.setColor(Color.RED);
        g.fillRect(x,y,32,32);
    }


}
