import java.util.Scanner;

public class WaterBottles {
  //Problem 1518 : Water Bottles
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number of bottles : ");;
    int bottles = sc.nextInt();
    System.out.println("Enter number of bottles to exchange : ");;
    int exchange = sc.nextInt();

    System.out.println(Waterb(bottles, exchange));

  }

  static int Waterb(int numB, int numE){
    int ans = numB;

    while (numB >= numE) {
      int newB = numB / numE;
      int rem = numB % numE;
      ans += newB;
      numB = newB + rem;
    }
    return ans;
  }
}
