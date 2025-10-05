package com.game.main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.GridBagLayout;

public class Window extends Canvas {

    private static final long serialVersionUID = -4522377144181753316L;

    private JFrame frame;
    private JLayeredPane layeredPane;

    public Window(int width, int height, String title, Game game) {
        frame = new JFrame(title);

        frame.setPreferredSize(new Dimension(width, height));
        frame.setMaximumSize(new Dimension(width, height));
        frame.setMinimumSize(new Dimension(width, height));

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);

        // LayeredPane to allow overlay
        layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(width, height));
        layeredPane.setMaximumSize(new Dimension(width, height));
        layeredPane.setMinimumSize(new Dimension(width, height));

        // Add your game (Canvas) at the bottom layer
        game.setBounds(0, 0, width, height);
        layeredPane.add(game, Integer.valueOf(0));
        frame.setContentPane(layeredPane);
        frame.pack();
        frame.setVisible(true);

        //game.start();
    }

    public void addButton(Button button) {
    	
    	Panel buttonPanel = new Panel(new GridBagLayout()); 
    	button.setPreferredSize(new Dimension(100,30));

    	
    	GridBagConstraints gbc = new GridBagConstraints();
    	gbc.gridx = 0;
    	gbc.gridy = 0;
    	gbc.insets = new Insets(150,0,0,0);
    	
    	// Make sure buttonPanel fills the whole game area
    	buttonPanel.setBounds(0, 0, frame.getWidth(), frame.getHeight());
    	//buttonPanel.setOpaque(false);

    	buttonPanel.add(button, gbc);
    	
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Button clicked!");
            }
        });
        layeredPane.add(buttonPanel, Integer.valueOf(1)); // button is above the canvas
        layeredPane.repaint();
    }
}