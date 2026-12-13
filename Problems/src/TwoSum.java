import java.util.Arrays;
import java.util.Scanner;

public class TwoSum {
  //Problem 1 : Two Sum
  public static void main(String[] args) {
    int[] nums = {1, 3, 5, 6, 8};
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the target you want : ");
    int target = sc.nextInt();
    System.out.println(Arrays.toString(Sum(nums, target)));

  }

  static int[] Sum(int[] nums, int target) {
    int[] ans = new int[2];
    for (int i = 0; i < nums.length; i++) {
      for (int j = i + 1; j < nums.length; j++) {
        if (nums[i] + nums[j] == target) {
          ans[0] = i;
          ans[1] = j;
          break;
        }
      }
    }
    return ans;
  }
}
