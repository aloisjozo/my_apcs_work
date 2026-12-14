public class CountZNames
{
	public static int countZNames(String[] names)
	{
		int zNameCount = 0;
		for(int i=0; i<names.length; i++)
		{
			if(names[i].substring(0,1).equals("z") || names[i].substring(0,1).equals("Z"))
			{
				zNameCount+= names[i].length();
			}
		}
		return zNameCount;
	}
	public static void testCountZNames(String[] names, int expected)
	{
		int result = countZNames(names);

		System.out.println("expected: " + expected + " result: " + result);
		
		if(result == expected)
		{
			System.out.println("Expected");
		}
		else
		{
			System.out.println("Unexpected");
		}
	}
	
	public static void main(String[] args)
	{
		String[] names = {"zombie", "zara", "Zane"};
		String[] names1 = {"Hattie", "Zab", "Who"};
		String[] names2 = {"Hazel", "Bazzy", "Razzle"};
		
		testCountZNames(names, 14);
		testCountZNames(names1, 3);
		testCountZNames(names2, 0);
	}
	
}
