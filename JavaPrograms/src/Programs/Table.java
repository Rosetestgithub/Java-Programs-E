package Programs;

public class Table{
int num1=5;
int i=1;

public void findTable(){
while(i<=10){
System.out.println(i+"*"+num1+"="+(num1*i));
i++;
}

}
public static void main(String[] args){
Table table=new Table();
table.findTable();
}
}