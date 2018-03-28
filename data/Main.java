package data;

import org.lwjgl.opengl.Display;

import helpers.Clock;
import helpers.StateManager;

import static helpers.Artist.*;

public class Main
{
	public Main()
	{
		beginSession();
		
		while(!Display.isCloseRequested())
		{
			StateManager.update();
			Clock.update();
			
			Display.update();
			Display.sync(60);
		}
		
		Display.destroy();
	}
	
	public static void main(String[] args)
	{
		new Main();
	}
}
