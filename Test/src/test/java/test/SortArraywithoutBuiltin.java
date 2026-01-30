package test;

public class SortArraywithoutBuiltin {
public static void main(String[] args) {
	
	int[] arr= {12,23,24,21,34,89};
	for(int i=0;i<arr.length;i++) {
		for(int j=0;j<arr.length-i-1;j++) {
			if(arr[j]>arr[j+1]) {
				int temp=arr[j];
				arr[j]=arr[j+1];
				arr[j+1]=temp;
			}
		}
	}
	for(int a=0;a<arr.length;a++) {
		System.out.println(arr[a]);
	}
	
}

}
