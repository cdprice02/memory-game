package data;

import static helpers.Artist.*;

import java.awt.TextField;

import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.newdawn.slick.Color;

import helpers.StateManager;
import helpers.StateManager.GameState;
import ui.Button;
import ui.UI;
import ui.NewTextField;
import ui.Option;
import ui.OptionSet;

public class Options
{
	public UI optionsUI;
	private int currentTextField;
	private boolean leftMouseButtonDown;
	private Option[] difficultyOptions, AI, roundNumberOptions;

	public Options()
	{
		leftMouseButtonDown = false;
		
		optionsUI = new UI();
		//optionsUI.createMenu("Player Names", 0, 114, 1280, 114, 3, 1);
		//optionsUI.createMenu("Themes", 0, 228, 1280, 114, 6, 1);
		optionsUI.createMenu("AI Difficulty", 0, 342, 1280, 114, 5, 1);
		optionsUI.createMenu("Number of Rounds", 0, 456, 1280, 114, 2, 1);
		//optionsUI.createMenu("Bonus Game", 0, 570, 1280, 114, 4, 1);
		optionsUI.createMenu("General", 0, 0, 1280, 800, 0, 0);
		
		difficultyOptions = new Option[4];
		difficultyOptions[0] = new Option("Easy", quickLoad("easy"), quickLoad("redBox"), 51, 230, 256, 128);
		difficultyOptions[1] = new Option("Medium", quickLoad("medium"), quickLoad("redBox"), 356, 230, 256, 128);
		difficultyOptions[2] = new Option("Hard", quickLoad("hard"), quickLoad("redBox"), 663, 230, 256, 128);
		difficultyOptions[3] = new Option("God", quickLoad("god"), quickLoad("redBox"), 970, 230, 256, 128);
		optionsUI.getMenu("AI Difficulty").addOptionSet(new OptionSet("Difficulties", difficultyOptions));
		AI = new Option[1];
		AI[0] = new Option("AI", quickLoad("ai"), quickLoad("redBox"), 512, 51, 256, 128);
		optionsUI.getMenu("AI Difficulty").addOptionSet(new OptionSet("AI", AI));
		
		roundNumberOptions = new Option[4];
		roundNumberOptions[0] = new Option("1", quickLoad("one"), quickLoad("redBox"), 51, 409, 256, 128);
		roundNumberOptions[1] = new Option("3", quickLoad("three"), quickLoad("redBox"), 356, 409, 256, 128);
		roundNumberOptions[2] = new Option("5", quickLoad("five"), quickLoad("redBox"), 663, 409, 256, 128);
		roundNumberOptions[3] = new Option("7", quickLoad("seven"), quickLoad("redBox"), 970, 409, 256, 128);
		optionsUI.getMenu("Number of Rounds").addOptionSet(new OptionSet("Round Numbers", roundNumberOptions));
		
		optionsUI.addButton("Play", "PlayButton", 512, 588, 256, 128);
	}

	public void update()
	{
		if(Mouse.isButtonDown(0) && !leftMouseButtonDown)
		{
			if(optionsUI.getMenu("AI Difficulty").isOptionClicked("Difficulties"))
			{
				
			}
			else if(optionsUI.getMenu("AI Difficulty").isOptionClicked("AI"))
			{
				
			}
			else if(optionsUI.getMenu("Number of Rounds").isOptionClicked("Round Numbers"))
			{
				
			}
			else if(optionsUI.isButtonClicked("Play"))
			{
				for(Option o : optionsUI.getMenu("Number of Rounds").getOptionSet("Round Numbers").getOptions())
				{
					if(o == optionsUI.getMenu("Number of Rounds").getOptionSet("Round Numbers").getEnabledOption())
					{
						StateManager.maxRounds = Integer.parseInt(o.getName());
					}
				}
				if(optionsUI.getMenu("AI Difficulty").getOptionSet("AI").getOptions()[0].getEnabled())
				{
					StateManager.pvp = false;
				}
				else
				{
					StateManager.pvp = true;
				}
				if(optionsUI.getMenu("AI Difficulty").getOptionSet("Difficulties").getOptions()[0].getEnabled())
				{
					StateManager.AIDifficulty = "e";
				}
				else if(optionsUI.getMenu("AI Difficulty").getOptionSet("Difficulties").getOptions()[1].getEnabled())
				{
					StateManager.AIDifficulty = "m";
				}
				else if(optionsUI.getMenu("AI Difficulty").getOptionSet("Difficulties").getOptions()[2].getEnabled())
				{
					StateManager.AIDifficulty = "h";
				}
				else if(optionsUI.getMenu("AI Difficulty").getOptionSet("Difficulties").getOptions()[3].getEnabled())
				{
					StateManager.AIDifficulty = "g";
				}
				
				StateManager.setState(GameState.GAME);
			}
		}
		
		leftMouseButtonDown = Mouse.isButtonDown(0);
		
		while(Keyboard.next())
		{
			
		}
		
		draw();
	}

	public void draw()
	{
		drawQuadTex(quickLoad("defaultMenuBackground"), 0, 0, (int)(1280 * 1.6), (int)(900 * 1.4));

		optionsUI.draw();
	}
	
	/*private void nextTextField()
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
	}*/
}
