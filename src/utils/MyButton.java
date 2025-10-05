package utils;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.Rectangle;

public class MyButton {
    private String label;
    private int x, y, width, height;
    private Runnable onClick; 

    public MyButton(String label, int width, int height) {
        this.label = label;
        this.width = width;
        this.height = height;

        this.x = Coordinates.centerX(width);
        this.y = Coordinates.centerY(height);
    }


    public void render(Graphics g) {
        g.setColor(Color.gray);
        g.fillRect(x, y, width, height);

        g.setColor(Color.white);
        g.drawRect(x, y, width, height);

        Point labelPos = Coordinates.centerLabel(g, label, x, y, width, height);
        g.drawString(label, labelPos.x, labelPos.y);
    }

    // Set action
    public void setOnClick(Runnable action) {
        this.onClick = action;
    }

    // Called when mouse is pressed
    public void handleClick(int mouseX, int mouseY) {
        if (new Rectangle(x, y, width, height).contains(mouseX, mouseY)) {
            if (onClick != null) {
                onClick.run();
            }
        }
    }
}
