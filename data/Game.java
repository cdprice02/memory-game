package data;

import ui.Menu;
import ui.UI;

import static helpers.Artist.*;

import java.util.ArrayList;

import org.lwjgl.input.Mouse;
import org.newdawn.slick.opengl.Texture;

public class Game
{
	private Board board;
	private UI gameUI;
	private Texture gameOptionsMenuBackground, playerMenuBackground;
	private int player1Score, player2Score;
	private static int activePlayer;
	public static ArrayList<Integer> flippedTiles, availableMatches;
	public static boolean pvp;
	private static boolean paused;
	public boolean firstUpdate, roundEnded;
	private static Player[] players;

	public Game()
	{
		paused = true;
		firstUpdate = true;
		gameOptionsMenuBackground = quickLoad("gameOptionsMenuBackground");
		playerMenuBackground = quickLoad("playerMenuBackground");
		this.board = new Board(340, 180, 600, 600, 6, 6);
		this.gameUI = new UI();
		player1Score = 0;
		player2Score = 0;
		players = new Player[2]; 
		
		pvp = false; // set pvp according to player input
		
		if(pvp)
		{
			Player player1 = new Player(board, "Player 1", 0);
			Player player2 = new Player(board, "Player 2", 1);
			
			players[0] = player1;
			players[1] = player2;
		}
		else
		{
			Player player1 = new Player(board, "Player 1", 0);
			AI player2 = new AI(board, "AI", 1, "h");
			
			players[0] = player1;
			players[1] = player2;
		}
		
		activePlayer = 0;

		flippedTiles = new ArrayList<Integer>();
		availableMatches = new ArrayList<Integer>();
		
		roundEnded = false;
		
		setUpAvailableMatches();
		
		setupUI();
		
		players[activePlayer].setActive(true);
		
		//endRound(); //temporary //////////////////////////////////////////////////////////////////////
	}

	// creates all needed menus for the gameUI
	private void setupUI()
	{
		gameUI.createMenu("Game Options Menu", 0, 0, WIDTH, board.getY(), 0, 0);
		gameUI.createMenu("Player 1 Menu", 0, 180, 320, 640, 0, 0);
		gameUI.createMenu("Player 2 Menu", 960, 180, 320, 640, 0, 0);
		
		gameUI.addButton("Next Round", "tile_9", 600, 20);
	}
	
	private void setUpAvailableMatches()
	{
		while(availableMatches.size() > 0)
		{
			availableMatches.remove(availableMatches.size() - 1);
		}
		
		for(int i = 1; i <= 18; i++)
		{
			availableMatches.add(i);
		}
	}

	public void update()
	{
		draw();
		
		if(roundEnded)
		{
			if(players[0].getScore() > players[1].getScore())
			{
				gameUI.drawString(360, 360, players[0].getName() + " Wins!");
			}
			else if(players[1].getScore() > players[0].getScore())
			{
				gameUI.drawString(360, 360, players[1].getName() + " Wins!");
			}
			else
			{
				gameUI.drawString(360, 360, "Nobody Wins! It's a Tie");
			}
			
			while(Mouse.next())
			{
				if(gameUI.isButtonClicked("Next Round"))
				{
					nextRound();
				}
			}
		}
		else
		{
			players[0].update();
			players[1].update();
			
			player1Score = players[0].getScore();
			player2Score = players[1].getScore();
			
			if(!checkForTiles())
			{
				endRound();
			}
			
			draw();
		}
	}

	public void draw()
	{
		drawQuadTex(gameOptionsMenuBackground, gameUI.getMenu("Game Options Menu").getX(),
			gameUI.getMenu("Game Options Menu").getY(), 1280, 160);
		drawQuadTex(playerMenuBackground, 0, 160, 512, 1024);
		drawQuadTex(playerMenuBackground, 960, 160, 512, 1024);
		
		board.draw();
		gameUI.draw();
		
		gameUI.drawString(4, 3, "Score: " + player1Score);
		gameUI.drawString(200, 50, "Score: " + player2Score);
		
		gameUI.drawString(100, 20, players[activePlayer].getName() + "'s turn");
	}
	
	private void endRound()
	{
		players[0].active = true;
		players[1].active = false;
		
		roundEnded = true;
	}
	
	// checks for any tiles that are still not matched
	private boolean checkForTiles()
	{
		boolean answer = false;

		for(Tile[] tiles : board.getBoard())
		{
			for(Tile t : tiles)
			{
				if(!t.isFlipped())
				{
					answer = true;
				}
			}
		}

		return answer;
	}

	public static void setPaused(boolean pause)
	{
		paused = pause;
	}
	
	public static boolean isPaused()
	{
		return paused;
	}
	
	public static Player[] getPlayers()
	{
		return players;
	}
	
	public static int getActivePlayer()
	{
		return activePlayer;
	}
	
	public static void changeActivePlayer()
	{
		int startActive = 0;
		
		if(activePlayer == 0)
		{
			startActive = 0;
			activePlayer = 1;
		}
		else if(activePlayer == 1)
		{
			startActive = 1;
			activePlayer = 0;
		}
		
		players[activePlayer].setActive(true);
		players[startActive].setActive(false);
	}
	
	public static int[] undetermineTileNum(int tileNum)
	{
		int[] answer = new int[2];
		
		answer[0] = tileNum / 6;
		answer[1] = tileNum % 6;
		
		return answer;
	}
	
	public static void adjustAvailableMatches(int IDUsed)
	{
		for(int i = 0; i < availableMatches.size(); i++)
		{
			if(IDUsed == availableMatches.get(i))
			{
				availableMatches.remove(i);
			}
		}
	}
	
	public void nextRound()
	{
		roundEnded = false;
		
		board.reset();
		players[0].reset();
		players[1].reset();
		reset();
		
		players[0].setActive(true);
	}
	
	public void reset()
	{
		setUpAvailableMatches();
		
		while(flippedTiles.size() > 0)
		{
			flippedTiles.remove(flippedTiles.size() - 1);
		}
	}
}
