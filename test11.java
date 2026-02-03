import java.lang.*;
import java.util.Scanner;
class Test11{
   public static void main(String args[]){
     Scanner obj=new Scanner(System.in);
     System.out.println("Enter base of the triangle");
     float base = obj.nextFloat();
     System.out.println("Enter height of the triangle");
     float height = obj.nextFloat();
     float area = base*height/2;
     System.out.println("The area of the triangle is " +area);
}}