import java.lang.*;
import java.util.Scanner;
class Test4{
   public static void main(String args[]){
    Scanner obj = new Scanner(System.in);
    System.out.println("Enter birth date");
    int date = obj.nextInt();

    System.out.println("Enter birth date");
    int month = obj.nextInt();

    System.out.println("Enter birth date");
    int year = obj.nextInt();

    System.out.println("DoB is"+date "/" +month "/" +year);
    obj.close();
}
}