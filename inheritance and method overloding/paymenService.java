public class paymenService {

  void makePayment(int card_no ,int cvv){
    System.out.println("payment doen using card");

  }
  void makePayment(String upi_id){
    System.out.println("payment done using upi id");
  }
  void makePayment(String bank_name ,String IFSC_code){
    System.out.println("Payment done using net banking");

  }
  public static void main(String[] args) {
    paymenService s = new paymenService();
    s.makePayment("gaurav@ybl");
  }
}