import java.util.*;

public class ReverseAll
{
	public static String reverse(String s)
	{
		String result = "";
		
		for(int i = s.length()-1; i>=0; i--)
		{
			result += s.charAt(i);
		}
		return result;	
	}
	
	public static ArrayList<String> reverseAll(ArrayList<String> string)
	{
		ArrayList<String> result = new ArrayList<String>();
		for(int i = 0; i < string.size(); i++)
		{
			result.add(reverse(string.get(i)));
		}
		return result;
	}
	
	public static void main(String[] args)
	{
		ArrayList<String> reversees = new ArrayList<String>();
		reversees.add("cat");
		reversees.add("reverse");
		reversees.add("yoho");
		
		ArrayList<String> result = reverseAll(reversees);
		
		
		System.out.println(reversees);
		System.out.println(result);
	}
}
