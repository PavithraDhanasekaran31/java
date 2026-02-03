import java.lang.*;
import java.util.Scanner;
class Test13{
   public static void main(String args[]){
     Scanner obj=new Scanner(System.in);
     System.out.println("Enter the mass");
     float mass= obj.nextFloat();
     System.out.println("Enter the volume");
     float volume= obj.nextFloat();
     float density= mass/volume;
     System.out.println("The density is " +density);
}}