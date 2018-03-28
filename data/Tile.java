package data;

import static helpers.Artist.HEIGHT;
import static helpers.Artist.drawQuadTex;
import static helpers.Artist.quickLoad;

import static helpers.FileSorter.findTileByNumber;
import static helpers.FileSorter.fileIDs;

import org.newdawn.slick.opengl.Texture;

public class Tile
{
	private Texture[] textures;
	private int x, y, width, height, ID, numTile;
	private boolean flipped, clickable;

	public Tile(int ID, int x, int y, int width, int height, int numTile)
	{
		this.ID = ID;
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
		this.flipped = false;
		clickable = true;
		this.numTile = numTile;
		
		setupTextures();
	}

	public void update()
	{
		draw();
	}

	public void draw()
	{
		if(!flipped)
		{
			drawQuadTex(textures[0], x, y, width, height);
		}
		else if(flipped)
		{
			drawQuadTex(textures[1], x, y, width, height);
		}
	}

	public void flip()
	{
		if(!flipped)
		{
			flipped = true;
		}
		else if(flipped)
		{
			flipped = false;
		}
	}

	// checks if the tile is clicked
	public boolean isClicked(float mouseX, float tempMouseY)
	{
		float mouseY = HEIGHT - tempMouseY - 1;

		if(mouseX > x && mouseX < x + width && mouseY > y && mouseY < y + height)
		{
			return true;
		}

		return false;
	}

	// use ID to determine textures
	private void setupTextures()
	{
		String fileName = findTileByNumber(ID);
		
		textures = new Texture[2];
		textures[0] = quickLoad("whiteTile");
		
		if(fileName.equals("null"))
		{
			textures[1] = quickLoad("whiteTile");
		}
		else
		{
			textures[1] = quickLoad(fileName);
		}
	}

	public int getX()
	{
		return x;
	}

	public void setX(int x)
	{
		this.x = x;
	}

	public int getY()
	{
		return y;
	}

	public void setY(int y)
	{
		this.y = y;
	}

	public int getWidth()
	{
		return width;
	}

	public void setWidth(int width)
	{
		this.width = width;
	}

	public int getHeight()
	{
		return height;
	}

	public void setHeight(int height)
	{
		this.height = height;
	}

	public int getID()
	{
		return ID;
	}

	public void setID(int ID)
	{
		this.ID = ID;
	}

	public boolean isFlipped()
	{
		return flipped;
	}
	
	public boolean isClickable()
	{
		return clickable;
	}
	
	public void setClickable(boolean clickable)
	{
		this.clickable = clickable;
	}
	
	public int getTileNum()
	{
		return numTile;
	}
}
