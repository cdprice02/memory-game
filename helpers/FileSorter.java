package helpers;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class FileSorter
{
	private static File[] files, tileFiles;
	public static int[] fileIDs, tileIDs;
	private static ArrayList<String> tiles;

	public FileSorter()
	{
		files = new File("src/res/").listFiles();
		tiles = new ArrayList<String>();
		fileIDs = new int[files.length - 1];
		tileFiles = new File[fileIDs.length];
		tileIDs = new int[tileFiles.length];
		
		setup();
		
		sortByNumber();
	}
	
	public FileSorter(String directory)
	{
		files = new File(directory).listFiles();
		fileIDs = new int[files.length - 1];
		tileFiles = new File[fileIDs.length];
		tileIDs = new int[tileFiles.length];
		
		setup();
		
		sortByNumber();
	}

	// sets tileFiles and tileIDs accordingly
	private void setup()
	{	
		int count = 0;
		
		for(int i = 0; i < fileIDs.length; i++)
		{
			if(files[i + 1].getName().indexOf('_') >=0 && files[i + 1].getName().substring(0, files[i + 1].getName().lastIndexOf('_')).equals("tile"))
			{
				tiles.add(files[i + 1].getName());
				tileFiles[count] = files[i + 1];
				count++;
			}
			
			fileIDs[i] = extractNumber(files[i + 1].getName());
		}
		
		for(int i = 0; i < tiles.size(); i++)
		{
			tileIDs[i] = extractNumber(tiles.get(i));
		}
	}
	
	// sorts files by number in ascending order
	public static void sortByNumber()
	{
		Arrays.sort(files, new Comparator<File>()
		{
			@Override
			public int compare(File o1, File o2)
			{
				int n1 = extractNumber(o1.getName());
				int n2 = extractNumber(o2.getName());

				return n1 - n2;
			}
		});
	}

	// extracts the number out of a file
	public static int extractNumber(String name)
	{
		int i = 0;

		try
		{
			int s = name.indexOf('_') + 1;
			int e = name.lastIndexOf('.');
			String number = name.substring(s, e);

			i = Integer.parseInt(number);
		}
		catch(Exception e)
		{
			i = 0; // if filename does not match the format then default to 0
		}
		
		return i;
	}

	// finds a file by a specified number
	public static String findFileByNumber(int fileNumber)
	{	
		String fileName = "null";
		
		try
		{
			for(int i = 1; i < files.length; i++)
			{	
				if(fileIDs[i - 1] == fileNumber)
				{	
					fileName = files[i].getName();
				}
			}
		}
		
		catch(Exception e)
		{
			fileName = "null";
		}
		
		if(!fileName.equals("null"))
		{
			fileName = fileName.substring(0, fileName.lastIndexOf('.'));
		}
		
		return fileName;
	}
	
	public static File getFile(String name)
	{
		for(File f : files)
		{
			if(f.getName() == name)
			{
				return f;
			}
		}
		
		return null;
	}
	
	// finds a tile by its number
	public static String findTileByNumber(int tileNumber)
	{
		String tileName = "null";
		
		try
		{
			for(int i = 0; i < tileFiles.length; i++)
			{
				if(tileIDs[i] == tileNumber)
				{
					tileName = tileFiles[i].getName();
				}
			}
		}
		
		catch(Exception e)
		{
			tileName = "null";
		}
		
		if(!tileName.equals("null"))
		{
			tileName = tileName.substring(0, tileName.lastIndexOf('.'));
		}
		
		return tileName;
	}
}
