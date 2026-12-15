public class MaximumNum {
  public static void main(String[] args) {
    int a = 10, b = 20, c = 15;
    if (a > b && a > c) {
      System.out.println(a + " is the maximum number.");
    } else if (b > a && b > c) {
      System.out.println(b + " is the maximum number.");
    } else {
      System.out.println(c + " is the maximum number.");
    }
  }
}
