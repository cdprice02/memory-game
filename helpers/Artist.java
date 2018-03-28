package helpers;

import static org.lwjgl.opengl.GL11.*;

import java.io.IOException;
import java.io.InputStream;

import org.lwjgl.LWJGLException;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;
import org.lwjgl.opengl.GL11;
import org.newdawn.slick.opengl.Texture;
import org.newdawn.slick.opengl.TextureLoader;
import org.newdawn.slick.util.ResourceLoader;

public class Artist
{
	public static final int HEIGHT = 800, WIDTH = 1280, TILE_SIZE = 80;
	// public static final double DIMENSION_MULTIPLIER = 1.6; 
	// PICTURES ARE WEIRD SOMETIMES
	public static FileSorter fileSorter;

	public static void beginSession()
	{
		Display.setTitle("Memory Game");
		try
		{
			Display.setDisplayMode(new DisplayMode(WIDTH, HEIGHT));
			Display.create();
		}
		catch(LWJGLException e)
		{
			e.printStackTrace();
		}
	
        GL11.glEnable(GL11.GL_BLEND);
        GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
  
		glMatrixMode(GL_PROJECTION);
		glLoadIdentity();
		glOrtho(0, WIDTH, HEIGHT, 0, 1, -1);
		glMatrixMode(GL_MODELVIEW);
		
		fileSorter = new FileSorter();
	}
	
	public static void drawQuad(float x, float y, float width, float height)
	{
		glBegin(GL_QUADS);
		glVertex2f(x, y); // top left
		glVertex2f(x + width, y); // top right
		glVertex2f(x + width, y + height); // bottom right
		glVertex2f(x, y + height); // bottom left
		glEnd();
	}
	

	public static boolean checkCollision(float x1, float y1, float width1, float height1, float x2, float y2,
		float width2, float height2)
	{
		if(x1 + width1 > x2 && x1 < x2 + width2 && y1 + height1 > y2 && y1 < y2 + height2)
		{
			return true;
		}

		return false;
	}

	public static void drawQuadTex(Texture tex, float x, float y, float width, float height)
	{
		tex.bind();
		glTranslatef(x, y, 0);

		glBegin(GL_QUADS);
		glTexCoord2f(0, 0);
		glVertex2f(0, 0);
		glTexCoord2f(1, 0);
		glVertex2f(width, 0);
		glTexCoord2f(1, 1);
		glVertex2f(width, height);
		glTexCoord2f(0, 1);
		glVertex2f(0, height);
		glEnd();

		glLoadIdentity();
	}

	public static void drawQuadTexRotate(Texture tex, float x, float y, float width, float height, float angle)
	{
		tex.bind();
		glTranslatef(x + width / 2, y + height / 2, 0);
		glRotatef(angle, 0, 0, 1);
		glTranslatef(-width / 2, -height / 2, 0);

		glBegin(GL_QUADS);
		glTexCoord2f(0, 0);
		glVertex2f(0, 0);
		glTexCoord2f(1, 0);
		glVertex2f(width, 0);
		glTexCoord2f(1, 1);
		glVertex2f(width, height);
		glTexCoord2f(0, 1);
		glVertex2f(0, height);
		glEnd();

		glLoadIdentity();
	}

	public static Texture loadTexture(String path, String fileType)
	{
		Texture tex = null;
		InputStream in = ResourceLoader.getResourceAsStream(path);
		try
		{
			tex = TextureLoader.getTexture(fileType, in);
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
		
		return tex;
	}

	public static Texture quickLoad(String name)
	{
		Texture tex = null;
		tex = loadTexture("res/" + name + ".png", "PNG");
		return tex;
	}
}
