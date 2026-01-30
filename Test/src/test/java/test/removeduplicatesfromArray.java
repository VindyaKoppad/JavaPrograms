package test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class removeduplicatesfromArray {
public static void main(String[] args) {
	int[] arr= {1,2,1,4,5,7};
	Set<Integer> unique=new HashSet<>();
	
	for(int a:arr) {
		unique.add(a);
	}
	Integer[] arr1=unique.toArray(new Integer[0]);
	
	System.out.println(Arrays.toString(arr1));
}
}
