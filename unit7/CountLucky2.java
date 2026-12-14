import java.util.*;

public class CountLucky2
{
	public static int countLucky2(ArrayList<Integer> values)
	{
		int howLucky = 0;
		for(int i=0; i<values.size(); i++)
		{
			
			int value = values.get(i);
			if(values.get(i)%7==0 || (values.get(i)-7)%10==0)
			{
				howLucky+=1;
			}
		}
		return howLucky;
		
	}
	public static void testCountLucky2(ArrayList<Integer> values, int expected)
	{
		int result = countLucky2(values);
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
		
		ArrayList<Integer> values = new ArrayList<Integer>();
		values.add(17);
		values.add(7);
		values.add(14);
		values.add(6);
		values.add(3);
		
		ArrayList<Integer> values1 = new ArrayList<Integer>();
		values1.add(18);
		values1.add(21);
		values1.add(4);
		values1.add(2);
		
		ArrayList<Integer> values2 = new ArrayList<Integer>();
		values2.add(9);
		values2.add(2);
		values2.add(3);
		values2.add(1);
		
		testCountLucky2(values, 3);
		testCountLucky2(values1, 1);
		testCountLucky2(values2, 0);
	}
}
