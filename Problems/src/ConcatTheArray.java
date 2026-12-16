import java.util.Arrays;

public class ConcatTheArray {
  public static void main(String[] args) {
    int[] nums = {1, 3,
            2, 1};
    System.out.println(Arrays.toString(concat(nums)));

  }

  static int[] concat(int[] nums){
    int[] ans = new int[(nums.length << 1)];
    for (int i = 0; i < nums.length; i++) {
      ans[i] = nums[i];
      ans[i + nums.length] = nums[i];
    }

    return ans;
  }
}
