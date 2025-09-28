package Programs;

public class Add{
int num1,num2,num3;

public Add(){
num1=10;
num2=20;
num3=30;
System.out.println("num1="+num1+"num2="+num2+"num3="+num3);
}

public Add(int num1,int num2){
this.num1=num1;
this.num2=num2;
this.num3=40;
}

public Add(int num1,int num2,int num3){
this.num1=num1;
this.num2=num2;
this.num3=num3;

}

public void getDetails(){
System.out.println("num1="+num1+"num2="+num2+"num3="+num3);
}

public static void main(String[] args){
Add add=new Add();
Add add1=new Add(10,50);
Add add2=new Add(100,200,300);
System.out.println("Details of the first constructor");
add.getDetails();
System.out.println("Details of the second constructor");
add1.getDetails();
System.out.println("Details of the third constructor");
add2.getDetails();

}
}