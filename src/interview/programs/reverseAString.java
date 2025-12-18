package interview.programs;

import java.util.Scanner;

public class reverseAString {
	
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter String to be reversed");
		
		String input = sc.next();
		
		String reverse ="";
		
		for(int i=input.length()-1;i>=0;i--)
		{
			reverse = reverse+input.charAt(i);
		}
		
		System.out.println("The Reversed String is :"+reverse);
	}

}
