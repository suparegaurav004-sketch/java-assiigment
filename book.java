import java.util.Scanner;
 class book {
  Scanner sc = new Scanner(System.in);
    int bookNO;
    String bookTitle;
    float price;
  void input(){
    
    System.out.println("Welcome to book store");
    System.out.println("Please emter the book number");
    bookNO =sc.nextInt();
    sc.nextLine();
    System.out.println("Enter book title");
    bookTitle = sc.nextLine();
    System.out.println("Enter book price ");
    price = sc.nextFloat();
  }
  void totalCost(int n){
    float total = price*n ; 
    System.out.println("Total coast of book "+ total);
  }
  void buy()  {

    System.out.println("Enter number copies you want buy");
      int n = sc.nextInt();
      totalCost(n);




  }
  public static void main(String[] args) {
    book b = new book();
    b.input();
    b.buy();
  }





}