package ui;

import org.newdawn.slick.opengl.Texture;

import static helpers.Artist.drawQuadTex;

public class Option extends Button
{
	Texture enabledTexture;
	private boolean enabled;
	
	public Option(String name, Texture texture, Texture enabledTexture, int x, int y)
	{
		super(name, texture, x, y);
		
		enabled = false;
		this.enabledTexture = enabledTexture;
	}
	
	public Option(String name, Texture texture, Texture enabledTexture, int x, int y, int width, int height)
	{
		super(name, texture, x, y, width, height);
		
		enabled = false;
		this.enabledTexture = enabledTexture;
	}
	
	public void draw()
	{
		if(enabled)
		{
			drawQuadTex(super.getTexture(), super.getX(), super.getY(), super.getWidth(), super.getHeight());
			drawQuadTex(enabledTexture, super.getX(), super.getY(), super.getWidth(), super.getHeight());
		}
		else
		{
			drawQuadTex(super.getTexture(), super.getX(), super.getY(), super.getWidth(), super.getHeight());
		}
	}

	public void enable()
	{
		enabled = true;
	}
	
	public void disable()
	{
		enabled = false;
	}
	
	public boolean getEnabled()
	{
		return enabled;
	}
}
