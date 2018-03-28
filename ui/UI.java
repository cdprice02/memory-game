package ui;

import static helpers.Artist.HEIGHT;
import static helpers.Artist.TILE_SIZE;
import static helpers.Artist.drawQuadTex;
import static helpers.Artist.quickLoad;

import java.awt.Font;
import java.util.ArrayList;

import org.lwjgl.input.Mouse;
import org.newdawn.slick.Color;
import org.newdawn.slick.TrueTypeFont;

public class UI
{
	private ArrayList<NewTextField> fieldList;
	private ArrayList<Button> buttonList;
	private ArrayList<Menu> menuList;
	private static TrueTypeFont font;
	private Font awtFont;

	public UI()
	{
		fieldList = new ArrayList<NewTextField>();
		buttonList = new ArrayList<Button>();
		menuList = new ArrayList<Menu>();
		awtFont = new Font("Arial", Font.BOLD, 24);
		font = new TrueTypeFont(awtFont, false);
	}
	
	public void drawString(int x, int y, String text)
	{
		font.drawString(x, y, text);
	}
	
	public static void drawStringS(int x, int y, String text)
	{
		font.drawString(x, y, text);
	}
	
	public void drawString(int x, int y, String text, Color color)
	{
		font.drawString(x, y, text, color);
	}

	public void addButton(String name, String textureName, int x, int y)
	{
		buttonList.add(new Button(name, quickLoad(textureName), x, y));
	}

	public void addButton(String name, String textureName, int x, int y, int width, int height)
	{
		buttonList.add(new Button(name, quickLoad(textureName), x, y, width, height));
	}
	
	public void addTextField(String name, int x, int y)
	{
		fieldList.add(new NewTextField(name, x, y, 200, 40, "text"));
	}

	public boolean isButtonClicked(String buttonName)
	{
		Button b = getButton(buttonName);
		float mouseY = HEIGHT - Mouse.getY() - 1;

		if(Mouse.getX() > b.getX() && Mouse.getX() < b.getX() + b.getWidth() && mouseY > b.getY()
			&& mouseY < b.getY() + b.getHeight())
		{
			return true;
		}

		return false;
	}

	private Button getButton(String buttonName)
	{
		for(Button b : buttonList)
		{
			if(b.getName().equals(buttonName))
			{
				return b;
			}
		}
		return null;
	}
	
	public void createMenu(String name, int x, int y, int width, int height, int optionsWidth, int optionsHeight)
	{
		menuList.add(new Menu(name, x, y, width, height, optionsWidth, optionsHeight));
	}
	
	public Menu getMenu(String name)
	{
		for(Menu m : menuList)
		{
			if(name == m.getName())
			{
				return m;
			}	
		}
		
		return null;
	}

	public void draw()
	{
		for(NewTextField f : fieldList)
		{
			f.draw();
		}
		
		for(Button b : buttonList)
		{
			drawQuadTex(b.getTexture(), b.getX(), b.getY(), b.getWidth(), b.getHeight());
		}
		
		for(Menu m : menuList)
		{
			m.draw();
		}
	}
}