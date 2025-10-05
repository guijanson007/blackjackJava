package com.game.main;

import java.awt.Graphics;

public interface Screen {
	void tick();

	void handleClick(Game game, Handler handler);

	void render(Game game, Graphics g, Handler handler);

}
