import java.util.* ;
public class PrimeCheck {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("enter num: ");
    int num=sc.nextInt();
    boolean CheckPrime=true;
    for(int i=2; i<num; i++) {
      if(num%i==0) {
        CheckPrime=false;
        break;
      }
    }
    if(CheckPrime) {
      System.out.println(num + " is a prime number.");
    } else {
      System.out.println(num + " is not a prime number.");
    }
  }
}
