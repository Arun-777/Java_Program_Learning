package interview.programs;

import java.util.LinkedHashMap;
import java.util.Map;

public class PrintDuplicateCharsInString {

	public static void main(String[]args)
	{
		String input="Java Programming Java";
		
		Map<Character,Integer> hm = new LinkedHashMap<>();
		
		for(int i=0;i<input.length();i++)
		{
			char ch = input.charAt(i);
			
			if(hm.containsKey(ch))
			{
				hm.put(ch,hm.get(ch)+1);
			}
			else
			{
				hm.put(ch, 1);
			}
		}
		
		System.out.println(hm); // printing character frequency
		
		for(char ch:hm.keySet())
		{
			if(hm.get(ch)>1)
			{
				System.out.println(ch+" :"+hm.get(ch));
			}
		}
		
	}
}
