package interview.programs;

public class MissingNumberInArray {
	
	public static void main(String[] args) {
        int[]arr={1,2,4,5};
        int n=5;
        
        // finding expected sum with help of formula
        int expectedsum=n*(n+1)/2;
        
        // declaring and initializing actualsum and missing sum as 0
        int actualsum=0;
        int missingnum=0;
        
        // using for loop to iterate through the array and finding the actual sum of values inside array
        for(int i=0;i<arr.length;i++)
        {
            actualsum=actualsum+arr[i];
        }
        
        // Finding the missing num
        missingnum=expectedsum-actualsum;
        // Printing all the details calculated along with missingnum
        System.out.println("Expected Sum:"+expectedsum);
        System.out.println("Actual Sum:"+actualsum);
        
        System.out.println("Missing num in the array:"+missingnum);
        
    }

}
