import java.util.Scanner;

public class atm {
  public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    System.out.println("Wlcome to atm");
    int balance = 10000;
    int choice ,amount;
    do{
         System.out.println("1 Diposit");
         System.out.println("2 Withdraw");
         System.out.println("3 check balance");
         System.out.println(" 4 exit");
         System.out.println("Please enter you choice");
         choice = sc.nextInt();
         switch (choice) {
          case 1:
            System.out.println("Enter the amout to deposit");
            amount=sc.nextInt();
            balance=balance+amount;
            System.out.println("Deposited succesfully");
            System.out.println("Current balnce  "+balance);
            
            break;
            case 2:
            System.out.println("Enter withdral amount ");
            amount=sc.nextInt();
            if(amount<=balance)
            {
              balance=balance-amount;
              System.out.println("Succesfully withdrawl");
              System.out.println("Current balance"+balance);

             }
             else{
              System.out.println("insufficent balance to withdrawl");

             }
            break;

          case 3:
            System.out.println("Current balance"+balance);
           break;
          case 4:
            System.out.println("thanks for using atm");
            break;
            default:
              System.out.println("invalid choice");




            


         }
        
          
         

    }
      while (choice !=4) ;
          sc.close();
          

  }

}
