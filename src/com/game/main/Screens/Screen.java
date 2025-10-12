package com.game.main.Screens;

import com.game.main.Game;
import com.game.main.Handler;

import java.awt.Graphics;

public interface Screen {
	void tick();

	void handleClick(Game game, Handler handler);

	void render(Game game, Graphics g, Handler handler);

}
