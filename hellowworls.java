import java.util.Scanner;

public class hellowworls {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Please enter the number");
    int no = sc.nextInt();
    if(no==0)
    {
      System.out.println("NUmber is zero");

    }
    else{
      if(no>0)
      {
        System.out.println(no+" Positive number");

      }
      else
      {
        System.out.println(no+" Number is negative");
      }
    }
  }

  
}