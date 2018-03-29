package ui;

public class OptionSet
{
	private Option[] options;
	private String name;

	public OptionSet(String name, Option[] options)
	{
		this.name = name;
		this.options = options;
	}

	public void optionClicked(Option o)
	{
		int optionNum = 0;

		for(int i = 0; i < options.length; i++)
		{
			if(options[i].equals(o))
			{
				optionNum = i;
			}
		}

		if(options[optionNum].getEnabled())
		{
			options[optionNum].disable();
		}
		else
		{
			options[optionNum].enable();
		}
		
		for(int i = 0; i < options.length; i++)
		{
			if(options[optionNum].getEnabled() && i == optionNum)
			{
				options[i].enable();
			}
			else
			{
				options[i].disable();
			}
		}
	}

	public Option[] getOptions()
	{
		return options;
	}

	public String getName()
	{
		return name;
	}

	public void draw()
	{
		for(Option o : options)
		{
			o.draw();
		}
	}
	
	public Option getEnabledOption()
	{
		for(Option o : options)
		{
			if(o.getEnabled())
			{
				return o;
			}
		}
		
		return null;
	}
}
