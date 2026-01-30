package test;

public class ReverseString {

	public static void main(String[] args) {
		
		String fname="Vindya";
		String str="";
//		
//		StringBuilder sb=new StringBuilder(fname);
//		
//		System.out.println(sb.reverse());
		
		for(int i=fname.length()-1; i>=0;i--) {
			

			str=str+fname.charAt(i);
		}
		
		System.out.println(str);
		
	}
}
