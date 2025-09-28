package Programs;

public class Calculator{
int a=10;int b=30; int c;
int ch=1;
public void calculate(){
System.out.println("Menu");
System.out.println("1. Addition");
System.out.println("2. Subtraction");
System.out.println("3. Multiplication");
System.out.println("4. Division");
switch(ch){

case 1: {
c=a+b;
System.out.println("Sum of the two numbers:"+c);
break;
}

case 2: {
c=a-b;
System.out.println("Difference of the two numbers:"+c);
break;
}

case 3: {
c=a*b;
System.out.println("Product of the two numbers:"+c);
break;
}

case 4: {
c=a/b;
System.out.println("Quotient of the two numbers:"+c);
break;
}

default: {
System.out.println("wrong entry");
}

}

}
public static void main(String[] args){
Calculator calculator=new Calculator();
calculator.calculate();
}
}