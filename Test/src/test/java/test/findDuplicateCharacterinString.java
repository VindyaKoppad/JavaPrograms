package test;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class findDuplicateCharacterinString {
public static void main(String[] args) {
	
	String str="java is a programming language";
	
	Map<Character,Integer> count=new HashMap<>();
	
	char[] strArray=str.toCharArray();
	for(char c:strArray) {
		if(count.containsKey(c)) {
			count.put(c, count.get(c)+1);
		}
		else {
			count.put(c, 1);
		}
	}
	
	System.out.println("Duplicate characters in String : "+str);
	Set<Map.Entry<Character, Integer>> entryset = count.entrySet();
	for(Entry<Character, Integer> entry:entryset) {
		System.out.println(entry.getKey() +"="+ entry.getValue());
	} 
	
}
}
