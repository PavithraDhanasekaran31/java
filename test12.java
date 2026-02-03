import java.lang.*;
import java.util.Scanner;
class Test12{
   public static void main(String args[]){
     Scanner obj=new Scanner(System.in);
     System.out.println("Enter radius of the circle");
     float r= obj.nextFloat();
     double area = 2*3.14*r;
     System.out.println("The area of the triangle is " +area);
}}