package interview.programs;

import java.util.HashMap;

public class CharFrequency {

	public static void main(String[]args)
	{
		String input ="Programming";
		HashMap<Character,Integer> freqmap = new HashMap<>();
		
		for(int i=0;i<input.length();i++)
		{
			char ch = input.charAt(i);
			
			if(freqmap.containsKey(ch))
			{
				freqmap.put(ch, freqmap.get(ch)+1);
			}
			else
			{
				freqmap.put(ch, 1);
			}
			
		}
		
		System.out.println("The frequency of characters are as below :");
		System.out.println(freqmap);
		
	}
}
