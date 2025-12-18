package interview.programs;

public class FindLargestSmallestInArray {

	public static void main(String[]args)
	{
		int[] arr = {12, 45, 7, 89, 23};
		
		int smallestnum=arr[0];
		int largestnum=arr[0];
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>largestnum)
			{
				largestnum=arr[i];
			}
			else if(arr[i]<smallestnum)
			{
				smallestnum=arr[i];
			}
		}
		
		System.out.println("Largest number in array: "+largestnum);
		System.out.println("Smallest number in array: "+smallestnum);
		
		
	}
}
