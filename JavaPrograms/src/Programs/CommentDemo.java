package Programs;

public class CommentDemo{ 
//This program is to show how comments work
//This is single line comment
public void display(){
System.out.println("This program shows the use of comments");
/* This comment is used for multiline comment
when we have to more than one lines we use multiline comments */
/** This comment is used for documentation comment
When we have to comment an entire document we use documentation comment */

}

public static void main(String[] args){
CommentDemo demo=new CommentDemo();
demo.display();
}
}