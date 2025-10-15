import java.util.*;
class twoD {
public static void main(String[]args){
Scanner s=new Scanner(System.in);
int row,column;
System.out.println("enter row size:")
row=s.nextInt();
System.out.println("enter column size")
column=s.nextInt();
int[][]arr=newInt[row][column];
System.out.println("you've enterd %row%column,total %d  elements")
for(i=0;i<arr.length;i++){
for(j=0;j<arr.length;j++){
arr[i][j]=s.nextInt();
}
}
System.out.println("enter row size:");
row=s.nextInt();
System.out.println("enter column size")
column=s.nextInt();
int[]arr1=new int[row][column];
System.out.println("you've entered %d rows *%d columns");
for(int i=0;i<arr1.length;i++) {
for(int j=0;j<arr1.length;j++) {
arr1[i][j]=s.nextInt();
}
}
System.out.println("array1 elements are:");
for(int i=0;i<arr.length;i++);
for(int j=0;j<arr.length;j++);
System.out.println(arr[i][j]+" ");
}
System.out.println();
}
system.out.println("array2 elements are:");
for(int i=0;i<arr1.length;i++){
for(int j=0;j<arr1.length;j++){
System.out.println(arr1[i][j]+" ");
}
System.out.println();
}
if(arr[0].length!=arr.length){
System.out.println("matrix multuiplication not possible");
else {
int[][]product=new Int[arr.length][arr1[0].length];
for(int i=0;i<arr.length;i++){
for(int j=0;j<arr.length;j++){
product[i][j]=0;
for(int k=0;k<arr[0].length;k++){
product[i][j]+=arr[i][k]*arr[k][j];
}
System.out.println("product of arry2 is:");
for(int i=0;i<product.length;i++){
for(int j=0;j<product.length;j++){
System.out.println(product[i][j]+" ");
}
System.out.println();
}
s.close();
}