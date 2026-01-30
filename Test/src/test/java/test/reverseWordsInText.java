package test;

public class reverseWordsInText {
public static void main(String[] args) {
	String text="Java is a programming language";
	String[] words=text.split(" ");
	String wordsplit="";
	
	String rev="";
	for(int i=0;i<words.length;i++) {
		String word=words[i];
		
		for(int j=word.length()-1;j>=0;j--) {
			wordsplit+=word.charAt(j);
		}
	} rev=wordsplit;
	System.out.println(rev);
}
}
