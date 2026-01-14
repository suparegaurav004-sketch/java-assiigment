import java.util.Scanner;

public class calculator {
  int num1;
  int num2;
  Scanner sc = new Scanner(System.in);
  void input(){
    System.out.println("Please enter the first number");
    num1=sc.nextInt();
    System.out.println("please enter the second number");
    num2=sc.nextInt();
    
  }
  int operation(){
    input();
    return 0;
  }

  
  

}
class add extends calculator{
  @Override
  int operation() {
    System.out.println("addation of number is"+(num1+num2));

    
    return super.operation();
  }
  
}
class sub extends calculator {
  
   @Override
   int operation() {
    System.out.println("Subraction of the number is"+ (num1-num2));
     return super.operation();
   }
public static void main(String[] args) {
add a = new add();
sub s = new sub();
a.operation();
s.operation();
}
  
}
