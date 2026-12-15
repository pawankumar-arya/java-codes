public class EqualNmber {
  public static void main(String[] args) {
    int a = 3, b = 4, c = 5;
    if (a == b && b == c) {
      System.out.println("All numbers are equal.");
    } else if (a == b || b == c || a == c) {
      System.out.println("Two numbers are equal.");
    } else {
      System.out.println("All numbers are different.");
    }
  }
}
