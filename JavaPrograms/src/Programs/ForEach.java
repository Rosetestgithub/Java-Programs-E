package Programs;

public class ForEach {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,2,3,4};
		for(int a:arr) {
			System.out.print(a+" ");
		}
		
		int arr2[][]= {{1,2},{3,4}};
		System.out.println();
		for(int[] a:arr2 ) {
			for(int b:a) {
				System.out.print(b+" ");
			}
			
			System.out.println();
		}
	}
	
	

}
