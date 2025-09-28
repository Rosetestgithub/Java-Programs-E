package Programs;

public class Addition{
int num1,num2,num3;

public void sum(){
num1=10;
num2=20;
num3=num1+num2;
System.out.println("sum of the two numbers:"+num3);
}

public int add(int num1,int num2){
this.num1=num1;
this.num2=num2;
num3=num1+num2;
return num3;
}

public static void main(String[] args){
Addition addition=new Addition();
addition.sum();
int num=addition.add(100,200);
System.out.println("sum of the two numbers with a return type:"+num);
}
}