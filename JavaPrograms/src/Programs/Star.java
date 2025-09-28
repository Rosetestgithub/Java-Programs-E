package Programs;

public class Star{
public void printStar(){
for(int i=0; i<5; i++){
for(int j=0; j<=i; j++){
System.out.print("*");
}
System.out.println();
}
}
public static void main(String[] args){
Star star=new Star();
star.printStar();
}
}