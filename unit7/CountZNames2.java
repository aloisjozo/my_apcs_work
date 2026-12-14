import java.util.*;

public class CountZNames2
{
	public static int countZNames2(ArrayList<String> names)
	{
		int zNameCount = 0;
		for(int i=0; i<names.size(); i++)
		{
			if(names.get(i).substring(0,1).equals("z") || names.get(i).substring(0,1).equals("Z"))
			{
				zNameCount+= names.get(i).length();
			}
		}
		return zNameCount;
	}
	public static void testCountZNames2(ArrayList<String> names, int expected)
	{
		int result = countZNames2(names);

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
		
		ArrayList<String> names = new ArrayList<String>();
        names.add("zombie");
        names.add("zara");
        names.add("Zane");
        
        ArrayList<String> names1 = new ArrayList<String>();
        names1.add("Hattie");
        names1.add("Zab");
        names1.add("Who");
        
         ArrayList<String> names2 = new ArrayList<String>();
        names2.add("Hazel");
        names2.add("Bazzy");
        names2.add("Razzle");
		
		testCountZNames2(names, 14);
		testCountZNames2(names1, 3);
		testCountZNames2(names2, 0);
	}
	
}

