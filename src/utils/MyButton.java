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

	public void addPadding(int top, int bottom, int left, int right) {
		this.y += top;
		this.y -= bottom;
		this.x += right;
		this.x -= left;
	}

	public void render(Graphics g, Color buttonColor) {
		g.setColor(buttonColor);
		g.fillRect(x, y, width, height);

		g.setColor(Color.black);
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
