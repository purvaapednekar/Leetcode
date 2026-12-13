import java.util.Scanner;

public class Palindrome {
  public static void main(String[] args) {
    //Problem : 9 -> Palindrome
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter num : ");
    int num = sc.nextInt();
    System.out.println(isPalindrome(num));

  }

  static boolean isPalindrome(int x) {
    int num = x;
    int revNum = 0;

    if(num < 0) {
      return false;
    }
    while (num > 0) {
      int d = num % 10;
      revNum = revNum *  10 + d;
      num /= 10;
    }

    return revNum == x;
  }
}