public class Fibonacci {
  public static void main(String[]args){
    int n = 5 ;
    int ft=0;
    int st=1;
    for(int i=0; i<=n; i++){
      int nextTerm = ft+st ;
      if(i==n){
        System.out.println(nextTerm);
      }
      ft = st ;
      st = nextTerm ;
    }
  }
}
