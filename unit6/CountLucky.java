public class CountLucky
{
	public static int countLucky(int[] values)
	{
		int howLucky = 0;
		
		for(int i=0; i<values.length; i++)
		{
			
			int value = values[i];
			if(values[i]%7==0 || (values[i]-7)%10==0)
			{
				howLucky+=1;
			}
		}
		return howLucky;
		
	}
	public static void testCountLucky(int[] values, int expected)
	{
		int result = countLucky(values);
		System.out.print("values: ");
		for(int value : values)
		System.out.print(value + ", ");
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
		int[] values = {17, 7, 14, 6, 3};
		int[] values1 = {18, 21, 4, 2};
		int[] values2 = {9, 2, 3, 1};
		
		testCountLucky(values, 3);
		testCountLucky(values1, 1);
		testCountLucky(values2, 0);
	}
}
