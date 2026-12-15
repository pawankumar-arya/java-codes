public class YoungOfThree {
  public static void main(String[] args) {
    int a = 3, b = 4, c = 5;
    if (a < b && a < c) {
      System.out.println(a + " is the youngest.");
    } else if (b < a && b < c) {
      System.out.println(b + " is the youngest.");
    } else {
      System.out.println(c + " is the youngest.");
    }
  }
}
