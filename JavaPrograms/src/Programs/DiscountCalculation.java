package Programs;

import java.util.Scanner;

public class DiscountCalculation {
	 double total_amt;
	 double final_amt;
	
	public void calculate(double total_amt) {
		this.total_amt=total_amt;
		if(total_amt>5000) {
			double discount=total_amt*20/100;
			final_amt=total_amt-discount;
			System.out.println("Final amount with discount:"+final_amt);
		}
		else {
			System.out.println("No Discount.Discount is only possible when Total amount is greater than 5000");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DiscountCalculation dc=new DiscountCalculation();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the total amount");
		int tot_amt=sc.nextInt();
		dc.calculate(tot_amt);
	}

}
