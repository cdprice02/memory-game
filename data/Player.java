package data;

import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

import static helpers.Clock.delta;

public class Player
{
	public Board board;
	private boolean rightMouseButtonDown, leftMouseButtonDown, firstTileClicked;
	public boolean matchTimeStart, wasMatch, active;
	public Tile firstTile, secondTile, currentTile;
	private int score, ID;
	public float timeSinceAttemptedMatch;
	private String name;

	public Player(Board board, String name, int ID)
	{
		this.board = board;
		this.ID = ID;
		this.name = name;

		score = 0;
		timeSinceAttemptedMatch = 0;

		rightMouseButtonDown = false;
		leftMouseButtonDown = false;
		firstTileClicked = false;
		matchTimeStart = false;
		wasMatch = false;
		active = false;
	}

	public void update()
	{
		// continues match time
		if(matchTimeStart)
		{
			timeSinceAttemptedMatch += delta();
		}
		
		// if the match time has finished, flip the tiles and change players if there was not a match
		if(timeSinceAttemptedMatch >= 2)
		{
			if(!wasMatch)
			{
				firstTile.flip();
				secondTile.flip();
				
				Game.changeActivePlayer();
			}

			endAttemptedMatchTime();
		}

		// Handle Mouse Input
		if(!Game.isPaused() && isActive())
		{
			if(Mouse.isButtonDown(0) && !leftMouseButtonDown)
			{
				if(getClickedTile(Mouse.getX(), Mouse.getY()) != null)
				{
					currentTile = getClickedTile(Mouse.getX(), Mouse.getY());
					
					pickTile(currentTile);
				}
			}
			if(Mouse.isButtonDown(1) && !rightMouseButtonDown)
			{

			}

			leftMouseButtonDown = Mouse.isButtonDown(0);
			rightMouseButtonDown = Mouse.isButtonDown(1);
			
			// Handles Keyboard Input
			while(Keyboard.next())
			{
				
			}
		}

		// if P is pressed, then unpause/pause the game
		while(Keyboard.next())
		{
			if(Keyboard.getEventKey() == Keyboard.KEY_P && Keyboard.getEventKeyState())
			{
				System.out.println("pause");

				if(Game.isPaused())
				{
					Game.setPaused(false);
				}
				else if(!Game.isPaused())
				{
					Game.setPaused(true);
				}
			}
		}
	}

	private boolean isActive()
	{
		return Game.getActivePlayer() == ID;
	}

	// checks if two tiles match
	private boolean checkForMatch(Tile tile1, Tile tile2)
	{
		if(board.isMatch(tile1, tile2))
		{
			wasMatch = true;
			
			Game.adjustAvailableMatches(tile1.getID());
			
			score(1);
			
			if(Game.pvp == false && Game.getActivePlayer() == 0 && getClickedTile(Mouse.getX(), Mouse.getY()) != null)
			{
				currentTile = getClickedTile(Mouse.getX(), Mouse.getY());
				
				pickTile(currentTile);
			}
		}
		else
		{
			if(Game.pvp == false && Game.getActivePlayer() == 1)
			{
				Game.changeActivePlayer();
			}
			
			wasMatch = false;

			System.out.println("Not a match");
		}
		
		return wasMatch;
	}

	// returns a tile if it is clicked
	private Tile getClickedTile(float mouseX, float mouseY)
	{
		for(int i = 0; i < board.getBoard().length; i++)
		{
			for(int j = 0; j < board.getBoard()[0].length; j++)
			{
				if(board.getTile(i, j).isClicked(mouseX, mouseY))
				{
					return board.getTile(i, j);
				}
			}
		}

		return null;
	}

	private void startAttemptedMatchTime()
	{
		matchTimeStart = true;
		active = false;
	}

	public void endAttemptedMatchTime()
	{
		matchTimeStart = false;
		timeSinceAttemptedMatch = 0;
		active = true;
	}

	public void score(int i)
	{
		score += i;
	}

	// picks a tile if possible to
	private void pickTile(Tile currentTile)
	{
		if(!matchTimeStart)
		{
			if(currentTile.isClickable())
			{
				currentTile.flip();

				if(!firstTileClicked)
				{
					firstTile = currentTile;
					Game.flippedTiles.add(firstTile.getTileNum());
					currentTile.setClickable(false);
					firstTileClicked = true;
				}
				else
				{
					secondTile = currentTile;
					Game.flippedTiles.add(secondTile.getTileNum());
					currentTile.setClickable(false);
					checkInput(firstTile, secondTile);

					firstTileClicked = false;
				}
			}
		}
	}

	// checks the input of tiles
	public boolean checkInput(Tile firstTile, Tile secondTile)
	{
		startAttemptedMatchTime();
		boolean isMatch = checkForMatch(firstTile, secondTile);

		if(!isMatch)
		{
			firstTile.setClickable(true);
			secondTile.setClickable(true);
			
			Game.flippedTiles.remove(Game.flippedTiles.size() - 1);
			Game.flippedTiles.remove(Game.flippedTiles.size() - 1);
		}
		
		return isMatch;
	}
	
	public void reset()
	{
		score = 0;
	}
	
	public String getName()
	{
		return name;
	}
	
	public int getScore()
	{
		return score;
	}
	
	public void setActive(boolean active)
	{
		this.active = active;
	}
}
