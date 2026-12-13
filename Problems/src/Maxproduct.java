public class Maxproduct {
  public static void main(String[] args) {
    int[] arr = {1, 2, 3 , 4, 5, 6};
    System.out.println(maxPro(arr));

  }

  static int maxPro(int[] nums) {
    int max = -1;
    int smax = -1;

    for (int i = 0; i < nums.length; i++) {
      if (max < nums[i]) {
        smax = max;
        max = nums[i];
      } else if (smax < nums[i]) {
        smax = nums[i];
      }
    }
    int ans = (max - 1) * (smax - 1);
    return ans;
  }
}
