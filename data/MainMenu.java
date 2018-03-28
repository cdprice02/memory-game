package data;

import static helpers.Artist.HEIGHT;
import static helpers.Artist.WIDTH;
import static helpers.Artist.TILE_SIZE;
import static helpers.Artist.drawQuadTex;
import static helpers.Artist.drawQuad;
import static helpers.Artist.quickLoad;

import org.lwjgl.input.Mouse;
import org.newdawn.slick.opengl.Texture;

import helpers.Artist;
import helpers.StateManager;
import helpers.StateManager.GameState;
import ui.UI;

import org.newdawn.slick.Color;

public class MainMenu
{
	private UI menuUI;
	private Texture texture = quickLoad("whiteTile");

	public MainMenu()
	{
		menuUI = new UI();
		int buttonWidth = 400, buttonHeight = 200, buttonX = (WIDTH / 2 - buttonWidth / 2);
		menuUI.addButton("Play", "PlayButton", buttonX, (int) (HEIGHT * 0.4f), buttonWidth, buttonHeight);
		menuUI.addButton("Options", "OptionsButton", buttonX, (int) (HEIGHT * 0.55f), buttonWidth, buttonHeight);
		menuUI.addButton("Quit", "exitButton", buttonX, (int) (HEIGHT * 0.7f), buttonWidth, buttonHeight);
	}

	// Check if button is clicked and if so do an action
	private void updateButtons()
	{
		if(Mouse.isButtonDown(0))
		{
			if(menuUI.isButtonClicked("Play"))
			{
				StateManager.setState(GameState.GAME);
			}

			if(menuUI.isButtonClicked("Options"))
			{
				//StateManager.setState(GameState.OPTIONS);
			}

			if(menuUI.isButtonClicked("Quit"))
			{
				System.exit(0);
			}
		}
	}

	public void update()
	{
		draw();
		menuUI.draw();
		updateButtons();
	}
	
	public void draw()
	{
		drawQuadTex(texture, 0, 0, Artist.WIDTH, Artist.HEIGHT);
		
		menuUI.drawString(20, 50, "Match 'em Up", Color.green);
	}
}
