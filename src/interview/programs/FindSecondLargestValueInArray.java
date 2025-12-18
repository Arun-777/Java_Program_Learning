package interview.programs;

public class FindSecondLargestValueInArray {
	
	public static void main(String[]args)
	{
		int[]arr = {35,12,75,60,17};
		
		int largest = Integer.MIN_VALUE;
		int secondlargest = Integer.MIN_VALUE;
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>largest)
			{
				secondlargest=largest;
				largest=arr[i];
			}
			
			else if(arr[i]>secondlargest && arr[i]!=largest)
			{
				secondlargest=arr[i];
			}
		}
		
		System.out.println("Second largest in the array is "+secondlargest);
	}

}
