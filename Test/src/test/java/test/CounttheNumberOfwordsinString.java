package test;

public class CounttheNumberOfwordsinString {
public static void main(String[] args) {
	
	String str="Java is a programming language";
	int count=0;
	
	String[] words=str.split(" ");
	count=words.length;
	System.out.println(count);
}
}
