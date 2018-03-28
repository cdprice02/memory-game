package data;

import static helpers.Artist.TILE_SIZE;
import static helpers.Artist.quickLoad;

import java.util.ArrayList;
import java.util.Random;

import static helpers.Artist.drawQuadTex;

import org.newdawn.slick.opengl.Texture;

import ui.UI;

public class Board
{
	private Tile[][] board;
	private int x, y, boardWidth, boardHeight, tilesWide, tilesHigh;
	private Texture background;
	private UI boardUI;
	private ArrayList<Integer> availableIDs;
	private Random rand;

	public Board(int x, int y, int boardWidth, int boardHeight, int tilesWide, int tilesHigh)
	{
		this.background = quickLoad("boardBackground");
		this.x = x;
		this.y = y;
		this.boardWidth = boardWidth;
		this.boardHeight = boardHeight;
		this.tilesWide = tilesWide;
		this.tilesHigh = tilesHigh;
		board = new Tile[tilesWide][tilesHigh];
		boardUI = new UI();
		rand = new Random();
		
		setupAvailableIDs();
		populateBoard();
		
		/*for(int i = 0; i < board.length; i++)
		{
			for(int j = 0; j < board[0].length; j++)
			{
				if(j < board[0].length - 1)
				{
					System.out.print(board[i][j].getID() + " ");
				}
				else
				{
					System.out.println(board[i][j].getID());
				}
			}
		}*/
	}

	public void update()
	{
		draw();
	}

	// draws the background and every tile on the board
	public void draw()
	{
		drawQuadTex(background, 320, 160, 640, 640);
		
		// draws every Tile in the Board
		for(int i = 0; i < board.length; i++)
		{
			for(int j = 0; j < board[0].length; j++)
			{
				board[i][j].draw();
			}
		}
	}
	
	// adds IDs based on the number of tiles
	private void setupAvailableIDs()
	{
		availableIDs = new ArrayList<Integer>();
		
		for(int i = 0; i < (tilesWide * tilesHigh) / 2; i++)
		{
			availableIDs.add(0);
		}
	}

	// populates the board with tiles of varying IDs
	private void populateBoard()
	{
		int[][] IDs = new int[tilesWide][tilesHigh];
		IDs = pickRandomIDs();
		
		int xSpacing = (boardWidth - (tilesWide * TILE_SIZE)) / (tilesWide + 1);
		int ySpacing = (boardHeight - (tilesHigh * TILE_SIZE)) / (tilesHigh + 1);

		int count = 1;
		
		for(int i = 0; i < board.length; i++)
		{
			for(int j = 0; j < board[0].length; j++)
			{
				board[i][j] = new Tile(IDs[i][j], x + j * (xSpacing + TILE_SIZE) + xSpacing,
					y + i * (ySpacing + TILE_SIZE) + ySpacing, TILE_SIZE, TILE_SIZE, count);
				
				count++;
			}
		}
	}
	
	// picks a random ID based on the IDs left in availableIDs
	private int[][] pickRandomIDs()
	{
		int ID = getRandomID();
		int[][] IDs = new int[tilesWide][tilesHigh];
		
		setupAvailableIDs();
		
		for(int i = 0; i < IDs.length; i++)
		{
			for(int j = 0; j < IDs[0].length; j++)
			{
				ID = getRandomID(); // resets ID so that pairs are not next to one another
				
				// tries to find an ID that does not have a pair
				while(availableIDs.get(ID - 1) >= 2)
				{
					ID = getRandomID();
				}
				
				IDs[i][j] = ID;
				availableIDs.set(ID - 1, availableIDs.get(ID - 1) + 1);
			}
		}
		
		return IDs;
	}
	
	// gets a random ID number
	private int getRandomID()
	{
		int ID = 0;
		
		ID = rand.nextInt(availableIDs.size()) + 1;
		
		return ID;
	}
	
	// checks if two tiles are a match
	public boolean isMatch(Tile tile1, Tile tile2)
	{
		if(tile1.getID() == tile2.getID())
		{
			return true;
		}
		
		return false;
	}
	
	public void reset()
	{	
		for(int i = 0; i < board.length; i++)
		{
			for(int j = 0; j < board[0].length; j++)
			{
				getTile(i, j).flip();
				getTile(i, j).setClickable(true);
			}
		}

		populateBoard();
	}

	// gets a tile on the board
	public Tile getTile(int xPlace, int yPlace)
	{
		return board[xPlace][yPlace];
	}
	
	public int getTileXPlace(int tileNum)
	{
		return tileNum / 6;
	}
	
	public int getTileYPlace(int tileNum)
	{
		return tileNum % 6;
	}

	public int getX()
	{
		return x;
	}

	public int getY()
	{
		return y;
	}

	public int getBoardWidth()
	{
		return boardWidth;
	}

	public int getBoardHeight()
	{
		return boardHeight;
	}

	public int getTilesWide()
	{
		return tilesWide;
	}

	public int getTilesHigh()
	{
		return tilesHigh;
	}
	
	public Tile[][] getBoard()
	{
		return board;
	}
}
