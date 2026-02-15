package Programs;

public class StaticDemo{
static int var1=10;
int var2=20;


public static void display(){
System.out.println("static data value"+var1);
}

public void displayData(){
System.out.println("Instance data value"+var2);
}

public static void main(String[] args){
StaticDemo sd=new StaticDemo();
StaticDemo.display();
sd.displayData();
System.out.println(var1);
System.out.println(sd.var2);
}
}