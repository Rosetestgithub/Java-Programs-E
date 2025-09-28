package Programs;

public class Squares{
int i=1;
public void findSquares(){
do{
System.out.println(i*i);
i++;
}while(i<=10);
}

public static void main(String[] args){
Squares squares=new Squares();
squares.findSquares();
}
}