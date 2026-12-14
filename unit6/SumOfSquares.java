public class SumOfSquares
{
	public static int sumOfSquares(int[] values)
	{
		int sum = 0;
		
		for(int i = 0; i<values.length; i++)
		{
			int value = values[i];
			sum+= value*value;
		}
		return sum;
	}
	
	public static void testSumOfSquares(int[] values, int expected)
	{
		int result = sumOfSquares(values);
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
		int[] values = {1,2,3};
		int[] values1 = {5,3,7};
		int[] values2 = {9,1,3};
		
		testSumOfSquares(values, 14);
		testSumOfSquares(values1, 83);
		testSumOfSquares(values2, 91);
	}
}
