package interview.programs;

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeatingChar {
	
	/*Count frequency of each character from the input string
	 * Preserve insertion order
	 * Find the first character with count=1
	 * 
	 */

	public static void main(String[]args)
	{
		String input="automation";
		Map<Character,Integer>hm = new LinkedHashMap<>();
		for(int i=0;i<input.length();i++)
		{
			char ch= input.charAt(i);
			
			//hm.put(ch, hm.getOrDefault(ch, 0)+1); -- The below if statement can also be achieved with this
			
			if(hm.containsKey(ch))
			{
				hm.put(ch, hm.get(ch)+1);
			}
			else
			{
				hm.put(ch, 1);
			}
		}
			
		System.out.println(hm);
		
			// to print the first non repeating character from map
		
		for(Map.Entry<Character, Integer> entry:hm.entrySet())
		{
			if(entry.getValue()==1)
			{
				System.out.println("First Non Repeating Character: "+entry.getKey());
				break;
			}
		}
			
			
		}
	}

/* other way to write the program
 * 
// Use this editor to write, compile and run your Java code online
import java.util.Map;
import java.util.LinkedHashMap;
class Main {
    public static void main(String[] args) {
    
    String input ="Automation Testing";
    input=input.toLowerCase();
    Map<Character,Integer>hm = new LinkedHashMap<>();
    
    for(int i=0;i<input.length();i++)
    {
        char ch = input.charAt(i);
        
        hm.put(ch,hm.getOrDefault(ch,0)+1);
    }
    
    System.out.println(hm);
    
    for(Character ch : hm.keySet())
    {
        if(hm.get(ch)==1)
        {
            System.out.println(ch+" "+hm.get(ch));
            break;
        }
    }
    
    }
    
}
 * 
 */
 
