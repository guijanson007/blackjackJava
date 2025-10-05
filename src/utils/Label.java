package utils;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;

public class Label {
	private String text;
	private int x, y;
	private Color color;
	private Font font;
	int fontSize;

	public Label(String text, int x, int y, int fontSize) {
		this.text = text;
		this.x = x;
		this.y = y;
		this.color = Color.black;
		this.font = new Font("Arial", Font.PLAIN, fontSize);
	}

	public void render(Graphics g) {
		g.setColor(color);
		g.setFont(font);
		g.drawString(text, x, y);
	}

	public void center(Graphics g, int containerWidth, int containerHeight) {
		FontMetrics fm = g.getFontMetrics();
		int textWidth = fm.stringWidth(text);
		this.x = (containerWidth - (textWidth + 100)) / 2;
		this.y = (containerHeight - 50) / 2;
	}

	// setters
	public void setText(String text) {
		this.text = text;
	}

	public void setColor(Color c) {
		this.color = c;
	}

	public void setFont(Font f) {
		this.font = f;
	}
}
