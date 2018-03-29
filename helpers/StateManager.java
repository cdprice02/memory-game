package helpers;

import data.Game;
import data.MainMenu;
import data.Options;

public class StateManager
{
	public static enum GameState
	{
		MAINMENU, GAME, OPTIONS;
	}

	public static GameState gameState = GameState.MAINMENU;
	public static Game game;
	public static MainMenu mainMenu;
	public static Options options;
	public static int maxRounds = 1;
	public static boolean pvp = false;
	public static String AIDifficulty = "e";

	public static void update()
	{
		switch(gameState)
		{
			case GAME:
				if(game == null)
				{
					game = new Game(maxRounds, pvp, AIDifficulty);
				}
				if(!game.isPaused())
				{
					game.update();
				}
				if(game.firstUpdate)
				{
					game.setPaused(false);
					game.firstUpdate = false;
				}
				break;
			case MAINMENU:
				if(mainMenu == null)
				{
					mainMenu = new MainMenu();
				}
				mainMenu.update();
				break;
			case OPTIONS:
				if(options == null)
				{
					options = new Options();
				}
				options.update();
				break;
		}
	}
	
	public static void setState(GameState newState)
	{
		gameState = newState;
	}
}
