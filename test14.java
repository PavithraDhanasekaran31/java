import java.lang.*;
import java.util.Scanner;
class Test14{
   public static void main(String args[]){
     Scanner obj=new Scanner(System.in);
     System.out.println("Enter a num");
     float a= obj.nextFloat();
     System.out.println("Enter a num");
     float b= obj.nextFloat();
     System.out.println("The density is " + ((a>b)?"A is greater":"B is greatr"));
}}