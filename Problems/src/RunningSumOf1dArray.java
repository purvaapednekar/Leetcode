import java.util.Arrays;

public class RunningSumOf1dArray {
  public static void main(String[] args) {
    int[] nums = {3, 1, 2, 10, 1};
    System.out.println(Arrays.toString(runningSum(nums)));
  }

    static int[] runningSum(int[] nums) {
        int[] runningSum = new int[nums.length];

        for(int i = 0; i < nums.length; i++){
            if (i == 0) {
                runningSum[0] = nums[0];
            }
          if (i > 0) {
            runningSum[i] = nums[i] + runningSum[i - 1];
          }


        }
        return runningSum;
    }
}
