import java.util.Scanner;

public class Powerof2 {
  //Problem 231 : Power of 2
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Check the number : ");
    int num = sc.nextInt();
    System.out.println(Power(num));
  }

  static Boolean Power(int n) {
    if (n < 1) {
      return false;
    } else if (n == 1) {
      return true;
    }else{
      while(n % 2 == 0){
        n /= 2;
      }

      if (n == 1) {
        return true;
      } else {
        return false;
      }
    }
  }
}
