package Programs;

public class VariablesDemo{
int var1,var2,sum; //instance variables
public void add(){

int a=10; int b=20;//local variables
var1=a; 
var2=b;
sum=var1+var2;
System.out.println("sum of the two numbers: "+sum);

}

public void addition(int var1, int var2){

this.var1=var1;
this.var2=var2;
sum=var1+var2;
System.out.println("sum of the two numbers: "+sum);
}

public static void main(String[] args){

VariablesDemo demo=new VariablesDemo();
demo.add();
demo.addition(100,200);
}

}