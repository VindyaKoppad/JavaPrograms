package test;

public class revereseNumber {

	public static void main(String[] args) {
		int n=10459;
		int rev=0;
		
		while(n!=0) {
			int rem=n%10;
			rev=rev*10+rem;
			n=n/10;
		}
		
		System.out.println(rev);
		
		
	}
}
