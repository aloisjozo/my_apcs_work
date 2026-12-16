import java.util.*;

public class FilterBadScores
{
	public static ArrayList<Double> filterBadScores(ArrayList<Double> scores)
	{
		ArrayList<Double> result = new ArrayList<Double>();
		for(int i = 0; i<scores.size(); i++)
		{
			double score = scores.get(i);
			if(score < 50)
			{
				result.add(score);
			}
		}
		return result;
	}
	
	public static void testFilterBadScores(ArrayList<Double> scores, ArrayList<Double> expected)
	{
		ArrayList<Double> result = filterBadScores(scores);
		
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
		
		
		ArrayList<Double> scores = new ArrayList<Double>();
		scores.add(49.5);
		scores.add(60.2);
		scores.add(98.9);
		
		ArrayList<Double> result = filterBadScores(scores);
		
		/*for(double score : scores)
			System.out.print(score + ", ");*/
		
		System.out.println(scores);
		System.out.println(result);
		
		//return scores;
		//ArrayList<Double> scores1 = new ArrayList<Double>();
		//scores1.add(92);
		//scores1.add(43);
		//scores1.add(32);
		
		//ArrayList<Double> scores2 = new ArrayList<Double>();
		//scores2.add(80);
		//scores2.add(82);
		//scores2.add(73);
		
		//testFilterBadScores(values, ArrayList<Double> {40});
		//testFilterBadScores(values1, ArrayList<Double> {43, 32});
		//testFilterBadScores(values2, ArrayList<Double> {});
	}
}
