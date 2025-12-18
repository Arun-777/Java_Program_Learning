package interview.programs;

public class ReversingWordInString {
	
	public static void main(String[] args) {
        String sentence="I Love Java";
        String reverseword="";
        String word[]=sentence.split(" ");
        
        for(int i=word.length-1;i>=0;i--)
        {
            reverseword=reverseword+word[i]+" ";
        }
        
        System.out.println("The reversed word is :"+reverseword);
        
    }
}