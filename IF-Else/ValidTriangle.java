public class ValidTriangle {
  public static void main(String[] args) {
    int a = 3, b = 4, c = 5;
    if (a + b > c && a + c > b && b + c > a) {
      System.out.println("The triangle is valid.");
    } else {
      System.out.println("The triangle is not valid.");
    }
  }
}
