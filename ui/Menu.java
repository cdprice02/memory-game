package ui;

import static helpers.Artist.HEIGHT;
import static helpers.Artist.TILE_SIZE;
import static helpers.Artist.quickLoad;
import static helpers.Artist.drawQuadTex;

import java.util.ArrayList;

import javax.swing.JLabel;

import org.lwjgl.input.Mouse;

public class Menu
{
	String name;
	private ArrayList<Button> menuButtons;
	private ArrayList<NewTextField> menuFields;
	private int x, y, width, height, buttonAmount, optionsWidth, optionsHeight, spacing;
	
	public Menu(String name, int x, int y, int width, int height, int optionsWidth, int optionsHeight)
	{
		this.name = name;
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
		this.buttonAmount = 0;
		this.optionsWidth = optionsWidth;
		this.optionsHeight = optionsHeight;
		this.spacing = (width - (optionsWidth * TILE_SIZE)) / (optionsWidth + 1);
		
		this.menuButtons = new ArrayList<Button>();
		this.menuFields = new ArrayList<NewTextField>();
	}
	
	public void addButton(Button b)
	{
		setButton(b);
	}
	
	public void addField(NewTextField f)
	{
		menuFields.add(f);
	}
	
	public void quickAdd(String name, String buttonTextureName)
	{
		Button b = new Button(name, quickLoad(buttonTextureName), 0, 0);
		
		setButton(b);
	}
	
	public void quickAdd(String name, String buttonTextureName, int width, int height)
	{
		Button b = new Button(name, quickLoad(buttonTextureName), 0, 0, width, height);
		
		setButton(b);
	}
	
	private void setButton(Button b)
	{
		if(optionsWidth != 0)
		{
			b.setY(y + (buttonAmount / 2) * TILE_SIZE);
		}
		b.setX(x + (buttonAmount % 2) * (spacing + TILE_SIZE) + spacing);
		buttonAmount++;
		menuButtons.add(b);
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
	
	public boolean isFieldClicked(String fieldName)
	{
		NewTextField f = getField(fieldName);
		float mouseY = HEIGHT - Mouse.getY() - 1;

		if(Mouse.getX() > f.getX() && Mouse.getX() < f.getX() + f.getWidth() && mouseY > f.getY()
			&& mouseY < f.getY() + f.getHeight())
		{
			return true;
		}

		return false;
	}
	
	public Button getButton(String buttonName)
	{
		for(Button b : menuButtons)
		{
			if(b.getName().equals(buttonName))
			{
				return b;
			}
		}
		return null;
	}
	
	public NewTextField getField(String fieldName)
	{
		for(NewTextField f : menuFields)
		{
			if(f.getName().equals(fieldName))
			{
				return f;
			}
		}
		return null;
	}
	
	public void draw()
	{
		for(Button b : menuButtons)
		{
			drawQuadTex(b.getTexture(), b.getX(), b.getY(), b.getWidth(), b.getHeight());
		}
		
		for(NewTextField f : menuFields)
		{
			f.draw();
		}
	}
	
	public String getName()
	{
		return name;
	}
	
	public int getX()
	{
		return x;
	}
	
	public int getY()
	{
		return y;
	}
	
	public int getWidth()
	{
		return width;
	}
	
	public int getHeight()
	{
		return height;
	}
	
}