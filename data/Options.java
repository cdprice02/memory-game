package data;

import static helpers.Artist.*;

import java.awt.TextField;

import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.newdawn.slick.Color;

import ui.Button;
import ui.UI;
import ui.NewTextField;

public class Options
{
	public UI optionsUI;
	private int currentTextField;

	public Options()
	{
		optionsUI = new UI();
		optionsUI.createMenu("Player Names", 0, 114, 1280, 114, 3, 1);
		optionsUI.createMenu("Themes", 0, 228, 1280, 114, 6, 1);
		optionsUI.createMenu("AI Difficulty", 0, 342, 1280, 114, 5, 1);
		optionsUI.createMenu("Number of Rounds", 0, 456, 1280, 114, 2, 1);
		optionsUI.createMenu("Bonus Game", 0, 570, 1280, 114, 4, 1);
		optionsUI.createMenu("General", 0, 0, 1280, 800, 0, 0);
		
		optionsUI.getMenu("Player Names").addButton(new Button("Enter Button", quickLoad("tile_3"), 900, 114, 100, 50));
		optionsUI.getMenu("Player Names").addField(new NewTextField("player1Input", 0, 0, 200, 40, "Player 1"));
		optionsUI.getMenu("Player Names").addField(new NewTextField("player2Input", 200, 0, 200, 40, "Player 2"));
		optionsUI.drawString(20, 114, "Enter Player Names: ", Color.white);
		
		currentTextField = 1;
		nextTextField();
	}

	public void update()
	{
		while(Mouse.next())
		{
			
		}
		
		while(Keyboard.next())
		{
			if(Keyboard.getEventKey() == Keyboard.KEY_TAB && Keyboard.getEventKeyState())
			{
				nextTextField();
			}
		}
		
		draw();
	}

	public void draw()
	{
		drawQuadTex(quickLoad("defaultMenuBackground"), 0, 0, 1280, 900);

		optionsUI.draw();
	}
	
	private void nextTextField()
	{	
		if(currentTextField == 1)
		{
			optionsUI.getMenu("Player Names").getField("player1Input").setActive(false);
			
			currentTextField = 0;
			
			optionsUI.getMenu("Player Names").getField("player2Input").setActive(true);
		}
		else
		{
			optionsUI.getMenu("Player Names").getField("player2Input").setActive(false);
			
			currentTextField = 1;
			
			optionsUI.getMenu("Player Names").getField("player1Input").setActive(true);
		}
	}
}
