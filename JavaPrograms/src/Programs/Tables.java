package Programs;

public class Tables{
int num=5;
public void printTable(){
for(int i=1; i<=10; i++){
System.out.println(i+"*"+num+"="+(i*num));
}
}

public static void main(String[] args){
Tables tables=new Tables();
tables.printTable();
}
}