package Programs;

import java.util.*;
public class Matrics{
 int[][] arr1=new int[4][2];
 int[][] arr2=new int[4][2];
 int[][] sum=new int[4][2];
Scanner sc=new Scanner(System.in);

public void assignData(int[][] arr){
for(int i=0; i<4; i++){
for(int j=0; j<2; j++){
arr[i][j]=sc.nextInt();
}
}
}

public void displayData(int[][] arr){
for(int i=0; i<4; i++){
for(int j=0; j<2; j++){
System.out.print(arr[i][j]+"\t");
}
System.out.println();
}
}

public void add(int[][] a, int[][] b){
for(int i=0; i<4; i++){
for(int j=0; j<2; j++){
sum[i][j]=a[i][j]+b[i][j];
}
}
}

public static void main(String[] args){
Matrics matrics=new Matrics();
System.out.println("Assign value to array1");
matrics.assignData(matrics.arr1);
System.out.println("Assign value to array2");
matrics.assignData(matrics.arr2);
matrics.add(matrics.arr1,matrics.arr2);
System.out.println("array1");
matrics.displayData(matrics.arr1);
System.out.println("Array2");
matrics.displayData(matrics.arr2);
System.out.println("Sum of the two numbers");
matrics.displayData(matrics.sum);
}
}