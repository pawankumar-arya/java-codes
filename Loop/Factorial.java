public class Factorial {
  public static void main(String[]args){
    int n = 5 ;
    int count = 1 ;
    for(int i=1; i<=n; i++){
      count *=i ;
      System.out.println(count);
    }
    count++ ;
  }
}
