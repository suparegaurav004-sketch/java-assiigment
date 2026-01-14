import java.util.Scanner;

public class cricket {
  Scanner sc = new Scanner(System.in);

  int bcode;
  String bname;
  int innings,notout;
  int run;
  float avg;

  void calavg(){
     avg = (float)run/(innings-notout);
  }

  


void readdata(){
  System.out.println("Enter bcode of the player  ");
  bcode = sc.nextInt();
  sc.nextLine();
  System.out.println("Enter the name of the playere ");
  bname=sc.nextLine();
  System.out.println("Enter the no of inning played by the player ");
  innings = sc.nextInt();
  System.out.println("Player not out number of times ");
  notout =sc.nextInt();
  System.out.println("Total no of run  ");
  run =sc.nextInt();
  calavg();


}
void display()
{
  System.out.println("-----Batman details------");
  System.out.println("Bcode of batsman  "+bcode);
  System.out.println("Name of batsman" +bname);
  System.out.println("Total no of inningd  "+innings);
  System.out.println("Total no of run "+run);
  System.out.println("Total no of NOTOUT "+notout);
  System.out.println("BEST average  "+avg);
}
public static void main(String[] args) {
  cricket c = new cricket();
  c.readdata();
  c.display();
}

}

