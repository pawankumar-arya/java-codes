public class printAllPrime {
  public static void main(String[] args) {
    int num=100;
    System.out.println("All prime numbers between 1 and " + num + " are: ");
    for(int i=2; i<=num; i++) {
      boolean CheckPrime=true;
      for(int j=2; j<i; j++) {
        if(i%j==0) {
          CheckPrime=false;
          break;
        }
      }
      if(CheckPrime) {
        System.out.print(i + " ");
      }
    }
  }
}
