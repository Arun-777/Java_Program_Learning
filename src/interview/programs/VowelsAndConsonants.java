package interview.programs;

public class VowelsAndConsonants {

	public static void main(String[]args)
	{
		String input="Automation Testing";
		int vowelcount=0;
		int consonantcount=0;
		
		input=input.toLowerCase();
		
		for(int i=0;i<input.length();i++)
		{
			char ch=input.charAt(i);
			
			if(ch=='a'||ch=='e'||ch=='i'||ch=='e'||ch=='u')
			{
				vowelcount++;
			}
			else if(ch>='a' && ch<='z')
			{
				consonantcount++;
			}
		}
		
		System.out.println("Vowelcount: "+vowelcount);
		System.out.println("Consonantcount: "+consonantcount);
	}
}
