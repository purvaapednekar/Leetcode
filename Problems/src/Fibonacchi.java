import java.util.Scanner;

public class Fibonacchi {
  public static void main(String[] args) {
    //Problem 509 : Fibonacchi number
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number : ");
    int num = sc.nextInt();
    System.out.println(Fibonacchi(num));
  }

  static int Fibonacchi(int num) {
    if (num == 0) {
      return 0;
    } else if (num == 1) {
      return 1;
    }else {
      int a = 0;
      int b = 1;
      int count = 2;

      while (count <= num) {
        int c = b;
        b += a;
        a = c;
        count++;
      }
      return b;
    }
  }
}
