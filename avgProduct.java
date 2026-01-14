import java.util.Scanner;

public class avgProduct {

  public static void main(String[] args) {
     int sum=0;
     int product =1 ;
     int count=0;
    Scanner sc = new Scanner(System.in);
    while (true) {
      System.out.println("Please enter a number or press q to exit a loop");
      String input =sc.next();

      if(input.equalsIgnoreCase("q")){
        break;
      }
      int num = Integer.parseInt(input);
      sum= sum+num;
      product=product*num;
      count++;
    }  
    if (count==0){
      System.out.println("no number enterd ");
    }
    else{
      System.out.println("sum is "+sum);
      System.out.println("product is"+product);
    }
    

  }
}