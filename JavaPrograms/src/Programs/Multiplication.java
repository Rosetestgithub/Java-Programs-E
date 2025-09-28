package Programs;

public class Multiplication{
static int num1,num2,num3;
static double var1,var2;

public void multiply(){
num1=10;
num2=30;
num3=num1*num2;
System.out.println("Product of the two numbers :"+num3);
}

public static void multiply(int a,int b){
num1=a;
num2=b;
num3=num1*num2;
System.out.println("Product of the two parameters :"+num3);
}

public static int multiply(int a,int b, int c){
num1=a;
num2=b;
num3=c;
int num4=num1*num2*num3;
return num4;
}

public static double multiply(double a,double b){
var1=a;
var2=b;
double var3=var1*var2; 
return var3;
}

public static void main(String[] args){
Multiplication m=new Multiplication();
m.multiply();
multiply(10,20);
int var1=multiply(10,20,30);
System.out.println("Product of three parameters with int return type:"+var1);
double var2=multiply(10.10,20.20);
System.out.println("Product of two parameters with double return type:"+var2);
}

}

