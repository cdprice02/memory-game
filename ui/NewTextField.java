package ui;

import java.awt.TextField;

import org.lwjgl.input.Keyboard;

public class NewTextField extends TextField
{
	private boolean active = false;
	private String name;
	private int x, y, maxWidth, maxHeight;
	
	public NewTextField(String name, int x, int y, int maxWidth, int maxHeight, String startText)
	{
		super();
		
		this.name = name;
		this.x = x;
		this.y = y;
		this.maxWidth = maxWidth;
		this.maxHeight = maxHeight;
		
		this.setText(startText);
	}
	
	public void update()
	{
		if(active)
		{
			while(Keyboard.next())
			{
				if(this.getWidth() <= maxWidth && Keyboard.getEventKey() != Keyboard.KEY_LSHIFT && Keyboard.getEventKey() != Keyboard.KEY_RSHIFT
					&& Keyboard.getEventKey() != Keyboard.KEY_FUNCTION
					&& Keyboard.getEventKey() != Keyboard.KEY_LCONTROL
					&& Keyboard.getEventKey() != Keyboard.KEY_RCONTROL && Keyboard.getEventKey() != Keyboard.KEY_LMETA
					&& Keyboard.getEventKey() != Keyboard.KEY_RMETA && Keyboard.getEventKey() != Keyboard.KEY_LMENU
					&& Keyboard.getEventKey() != Keyboard.KEY_RMENU && Keyboard.getEventKeyState())
				{
					this.setText(this.getText() + Keyboard.getEventCharacter());
				}
				else if(Keyboard.getEventKey() == Keyboard.KEY_BACK)
				{
					this.setText(this.getText().substring(0, this.getText().length() - 2));
				}
			}
		}
		
		draw();
	}
	
	public void draw()
	{
		UI.drawStringS(x, y, this.getText());
	}
	
	public void setActive(boolean active)
	{
		this.active = active;
	}
	
	public boolean getActive()
	{
		return active;
	}
}
