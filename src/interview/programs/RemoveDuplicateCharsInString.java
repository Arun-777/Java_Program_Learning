package interview.programs;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateCharsInString {
	
	public static void main(String[]args)
	{
		String input="programming";
		String res="";
		
		Set<Character> st = new LinkedHashSet<>();
		StringBuilder result = new StringBuilder();
		
		for(int i=0;i<input.length();i++)
		{
			char ch=input.charAt(i);
			
			st.add(ch);
		}
		
		/*for(char x:st)
		{
			result.append(x);
		}
		
		System.out.println(result.toString());*/
		
		for(Character x :st)
		{
			res=res+x;
		}
		
		System.out.println(res);
	}

}
