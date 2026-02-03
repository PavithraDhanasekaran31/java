import java.lang.*;
import java.util.Scanner;
class Test15{
   public static void main(String args[]){
     Scanner obj=new Scanner(System.in);
     System.out.println("Enter a num");
     float a= obj.nextFloat();
     System.out.println("The density is " + ((a>100)?"number is not within 100":"num is within 100"));
}}