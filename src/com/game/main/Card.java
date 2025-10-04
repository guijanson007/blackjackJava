package com.game.main;

import java.awt.*;
import java.nio.file.Path;

public class Card extends GameObject {
    public Card(int x, int y, ID id) {
        super(x,y,id);
    }

    public void tick() {}

    public void render(Graphics g) {
        g.setColor(Color.RED);
        g.fillRect(x,y,32,32);
    }


}
