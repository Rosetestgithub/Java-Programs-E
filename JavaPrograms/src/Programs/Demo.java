package Programs;

/*Write a program to 
a) add two integer numbers 
b) add one float number and one integer number 
c) print your name and age 
d) calculate area of Triangle*/


public class Demo{
int n1, n2, sum;


public void add1(){
n1=10; n2=10;
sum=n1+n2;
System.out.println("sum = "+sum);
}

public void add2(int n1,double n3){
double sum;
sum=n1+n3;
System.out.println("sum = "+sum);
}

public void printDetails(String name,int age){
System.out.println("name= "+name+" age= "+age);
}

public void areaofTriangle(){
double area,base=13,height=15.50;
area=1/2*base*height;
System.out.println("area= "+area);
}

public static void main(String[] args){
Demo d=new Demo();
d.add1();
d.add2(20,20.1);
d.printDetails("anu",23);
d.areaofTriangle();
}

}