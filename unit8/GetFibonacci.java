import java.util.*;

public class GetFibonacci
{
	public static ArrayList<Integer> getFibbonacci(int n)
	{
		ArrayList<Integer> result = new ArrayList<Integer>();

		int a = 0;
		int b = 1;
		int c = a+b;
		result.add(1);
		for(int i = 0; i<n; i++)
		{
			
			result.add(c);
			a = b;
			b = c;
			c = a+b;
		}
		return result;
	
	}
	
	
    public static void main(String[] args)
    {
        ArrayList<Integer> result = getFibbonacci(15);
        System.out.println(result);
    }

}
