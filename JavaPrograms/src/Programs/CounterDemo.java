package Programs;

public class CounterDemo{
int var1;
static int counter;

public void display(){
var1++;
System.out.println("Instance variable: "+var1);
}

public static void displayData(){
counter++;
System.out.println("Static variable: "+counter);
}

public static void main(String[] args){
CounterDemo demo=new CounterDemo();
demo.display();
demo.displayData();

CounterDemo demo1=new CounterDemo();
demo1.display();
demo1.displayData();
}

}