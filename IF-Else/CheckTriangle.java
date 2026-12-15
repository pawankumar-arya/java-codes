public class CheckTriangle {
  public static void main(String[]args){
    int a=3,b=4,c=5;
    if(a==b && b==c){
      System.out.println("equilateral triangle");
    }else if(a==b || b==c || a==c){
      System.out.println("isosceles triangle");
    }else{
      System.out.println("scalene triangle");
    }
  }
}
