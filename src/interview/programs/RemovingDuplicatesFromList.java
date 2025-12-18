package interview.programs;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class RemovingDuplicatesFromList {
	
	public static void main(String[]args)
    {
        List<Integer> lt = Arrays.asList(1, 2, 3, 2, 4, 3, 5);
        Set<Integer> st=new LinkedHashSet<>(lt);
        System.out.println(st);
    }

}
