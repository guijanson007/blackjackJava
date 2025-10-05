package com.game.main;

import javax.swing.*;

import utils.Coordinates;
import utils.MyButton;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferStrategy;
import java.nio.file.Paths;

public class Game extends Canvas implements Runnable {
    private static final long  serialVersionUID = -4522377144181753316L;
    int START_BUTTON_WIDTH = 100;
    int START_BUTTON_HEIGHT = 50;
    public static final int WIDTH = Coordinates.WIDTH,  HEIGHT = Coordinates.HEIGHT;
    private Thread thread;
    private boolean running = false;

    private Handler handler;
    MyButton startButton;

    public Game() {
        //Start Button
        startButton = new MyButton("Start", START_BUTTON_WIDTH, START_BUTTON_HEIGHT);
    	
        new Window(WIDTH, HEIGHT, "Game", this);
        
        //add listener
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                startButton.handleClick(e.getX(), e.getY());
            }
        });
        
        startButton.setOnClick(() -> {
            System.out.println("Start button clicked!");
            // e.g. change game state
        });
       
        
        handler = new Handler();
        Card card = new Card(100,100,10, "hearts", ID.Player);
        card.setImage(Paths.get("assets", "cards", "10_clubs_white.png"));
        handler.addObject(card);
    }

    public synchronized void start() {
        thread = new Thread(this);
        thread.start();
        running = true;
    }

    public synchronized void stop() {
        try {
            thread.join();
            running = false;
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void run() {
        long lastTime = System.nanoTime();
        double amountOfTicks = 60.0;
        double ns = 1000000000 / amountOfTicks;
        double delta = 0;
        long timer = System.currentTimeMillis();
        int frames = 0;
        while (running) {
            long now = System.nanoTime();
            delta += (now - lastTime) / ns;
            lastTime = now;
            while(delta >= 1) {
                tick();
                delta--;
            }
            if (running) {
                render();
            }
            frames++;

            if (System.currentTimeMillis() - timer > 1000) {
                timer += 1000;
                System.out.println("FPS: " + frames);
                frames = 0;
            }
        }
        stop();
    }

    public void tick() {
        handler.tick();
    }

    public void render() {
        BufferStrategy bs = this.getBufferStrategy();
        if (bs == null) {
            this.createBufferStrategy(3);
            return;
        }
        Graphics g = bs.getDrawGraphics();
        
        //Menu background
        g.setColor(Color.black);
        g.fillRect(0, 0, WIDTH, HEIGHT);
        
        startButton.render(g);
        
        handler.render(g);
        g.dispose();
        bs.show();
    }

    public static void main(String[] args) {
    	new Game();
    }
}
