import java.util.* ;
public class CountVowels {
  public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    System.out.print("enter sentence: ");
    String str=sc.nextLine() ;
    int vowelCount = 0 ;
    for(int i=0; i<str.length() ; i++){
      char ch = Character.toLowerCase(str.charAt(i));
      if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
        vowelCount ++ ;
      }
    }
    System.out.println(vowelCount) ;
    sc.close();
  }
}
