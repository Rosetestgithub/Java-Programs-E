package Programs;

public class Square{
int num1=1;
public void findSquare(){
System.out.println("number\t square");
while(num1<=10){
System.out.println(num1+"\t"+(num1*num1));
num1++;
}
}

public static void main(String[] args){
Square square=new Square();
square.findSquare();
}
}