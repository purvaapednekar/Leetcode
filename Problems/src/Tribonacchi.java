import java.util.Scanner;

public class Tribonacchi {
  public static void main(String[] args) {
    //Problem 1137 :  Tribonacchi
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number : ");
    int num = sc.nextInt();
    System.out.println(Tribo(num));
  }

  static int Tribo(int n) {
    if (n == 0){
      return 0;
    } else if (n == 1 || n == 2) {
      return 1;
    } else {
      int a = 0;
      int b = 1;
      int c = 1;
      int count = 3;
      while (count <= n){
        int temp = c;
        c = a + b + c;
        a = b;
        b = temp;
        count++;
      }
      return c;
    }
  }
}
