package Programs;

public class Summation{
int num1,num2,num3;
double var1,var2,var3;

public void sum(){
num1=10;
num2=20;
num3=num1+num2;
System.out.println("sum of the two numbers:"+num3);
}

public void sum(int num1, int num2){
this.num1=num1;
this.num2=num2;
num3=num1+num2;
System.out.println("sum of the two parameters:"+num3);
}

public int sum(int num1, int num2,int num3){
this.num1=num1;
this.num2=num2;
this.num3=num3;
int num4=num1+num2+num3;
return num4;
}

public double sum(double var1, double var2){
this.var1=var1;
this.var2=var2;
var3=var1+var2;
return var3;
}

public static void main(String[] args){
Summation summation=new Summation();
summation.sum();
summation.sum(10,20);
int num=summation.sum(100,200,300);
System.out.println("sum of the three number:"+num);
double var=summation.sum(100.20,50.50);
System.out.println("sum of the double values:"+var);
}
}