import java.util.*;

public class FindMax
{
    public static double findMax(double[] values)
    {
        if(values == null || values.length == 0)
        {
            return Double.MAX_VALUE;
		}
		
        double result = values[0];        
        for (double value : values)
        {
            if(value > result)
            {
                result = value;
			}
        }
        return result;
    }

	public static void testFindMax(double[] values, double expected)
	{
		double result = findMax(values);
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
		double[] values = {1,2,3};
		double[] values1 = {5,3,7};
		double[] values2 = {9,1,3};
		
		testFindMax(values, 3);
		testFindMax(values1, 7);
		testFindMax(values2, 9);
	}
}
