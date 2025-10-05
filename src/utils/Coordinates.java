package utils;

import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Point;

public class Coordinates {
	
	 public static final int WIDTH = 640;
	 public static final int HEIGHT = WIDTH / 12 * 9; // 480

	 // Center X for a component of width compWidth
	 public static int centerX(int compWidth) {
		 return (WIDTH - compWidth) / 2;
	 }
	 
	 //method overloading for different width
	 public static int centerX(int compWidth, int totalWidth) {
		 return (totalWidth - compWidth) / 2;
	 }

	 // Center Y for a component of height compHeight
	 public static int centerY(int compHeight) {
		 return (HEIGHT - compHeight) / 2;
	 }
	 
	//method overloading for different height
	public static int centerY(int compHeight, int totalHeight) {
		 return (totalHeight - compHeight) / 2;
	}

	 // Both together: return Point(x,y)
	public static Point center(int compWidth, int compHeight) {
		int x = (WIDTH - compWidth) / 2;
		int y = (HEIGHT - compHeight) / 2;
		return new Point(x, y);
	}
	
	public static Point centerLabel(Graphics g, String text, int compX, int compY, int compW, int compH) {
	    FontMetrics fm = g.getFontMetrics();
	    int textWidth = fm.stringWidth(text);
	    int textX = compX + (compW - textWidth) / 2;

	    int textY = compY + (compH - fm.getHeight()) / 2 + fm.getAscent();

	    return new Point(textX, textY);
	}
	
	public static Point centerWithPadding(int compW, int compH, int paddingX, int paddingY) {
	    int x = (WIDTH - compW) / 2 + paddingX;
	    int y = (HEIGHT - compH) / 2 + paddingY;
	    return new Point(x, y);
	}
}
