package Programs;

public class Discount{
int PurchaseAmt=15000;
public void calculateDiscount(){
if ((PurchaseAmt>=75000) && (PurchaseAmt<=100000)){
System.out.println("Discount percentage is 10%");
}

else if((PurchaseAmt>=50000) && (PurchaseAmt<75000)){
System.out.println("Discount percentage is 7%");
}

else if((PurchaseAmt>=25000) && (PurchaseAmt<50000)){
System.out.println("Discount percentage is 5%");
}

else if((PurchaseAmt>=5000) && (PurchaseAmt<25000)){
System.out.println("Discount percentage is 3%");
}

else{
System.out.println("No Discount");
}

}

public static void main(String[] args){
Discount discount=new Discount();
discount.calculateDiscount();
}
}