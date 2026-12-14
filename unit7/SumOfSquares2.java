import java.util.*;

public class SumOfSquares2
{
	public static int sumOfSquares2(ArrayList<Integer> values)
	{
		int sum = 0;
		
		for(int i = 0; i<values.size(); i++)
		{
			int value = values.get(i);
			sum+= value*value;
		}
		return sum;
	}
	
	public static void testSumOfSquares2(ArrayList<Integer> values, int expected)
	{
		int result = sumOfSquares2(values);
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
		values.add(1);
		values.add(2);
		values.add(3);
		
		ArrayList<Integer> values1 = new ArrayList<Integer>();
		values1.add(5);
		values1.add(3);
		values1.add(7);
		
		ArrayList<Integer> values2 = new ArrayList<Integer>();
		values2.add(9);
		values2.add(1);
		values2.add(3);
	
		
		testSumOfSquares2(values, 14);
		testSumOfSquares2(values1, 83);
		testSumOfSquares2(values2, 91);
	}
}

