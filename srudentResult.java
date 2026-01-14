import java.util.Scanner;

public class srudentResult {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("PLEASE ENTER THE AVERAGE OF MARKES");
    int avg = sc.nextInt();
    System.out.println("PLEASE ENTER YOUR ATTENDANCE PERCRNTAGE");
    int pre = sc.nextInt();
    if(pre<75)
    {
       System.out.println("fail");
    }
    else{
      if(avg>=75){
        System.out.println("Destinction");

      }
      else if(avg>=65){
        System.out.println("First class");

      }
      else if(avg>=50)
      {
        System.out.println("Second class");

      }
      else
      {
        System.out.println("fail");
      }
    }
  }
  
}
