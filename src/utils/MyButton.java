package utils;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;

public class MyButton {
	
	public MyButton (Graphics g, String label, int width, int height) {
		g.setColor(Color.gray); 
        g.fillRect(
        		Coordinates.centerX(width), 
        		Coordinates.centerY(height), 
        		width, 
        		height);
        
        g.setColor(Color.white);
        
        g.drawRect(
        		Coordinates.centerX(width), 
        		Coordinates.centerY(height), 
        		width, 
        		height); 
        
        Point labelPos = Coordinates.centerLabel(
        		g, 
        		label, 
        		Coordinates.centerX(width), 
        		Coordinates.centerY(height), 
        		width, 
        		height);
        
        g.drawString(label, labelPos.x, labelPos.y); 
	}
	
}
