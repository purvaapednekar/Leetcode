
public class Problem3738 {
  public static void main(String[] args) {
    int[] num = {4, 0, 5};
    System.out.println(longestSubarray(num));

  }

//  static int subArray(int[] nums) {
//    int count = 1;
//    int maxCount = 1;
//
//    for (int i = 1; i < nums.length; i++) {
//      if (nums[i] >= nums[i - 1]) {
//        count++;
//      } else {
//        count = 1;
//      }
//
//      if(count > maxCount){
//        maxCount = count;
//      }
//    }
//    return count;
//  }

  static int longestSubarray(int[] nums) {

    int n = nums.length;

    int[] left = new int[n];
    int[] right = new int[n];

    // Left side
    left[0] = 1;

    for (int i = 1; i < n; i++) {
      if (nums[i] >= nums[i - 1]) {
        left[i] = left[i - 1] + 1;
      } else {
        left[i] = 1;
      }
    }

    // Right side
    right[n - 1] = 1;

    for (int i = n - 2; i >= 0; i--) {
      if (nums[i] <= nums[i + 1]) {
        right[i] = right[i + 1] + 1;
      } else {
        right[i] = 1;
      }
    }

    int answer = 1;

    // Try replacing each element
    for (int i = 0; i < n; i++) {

      int l = 0;
      int r = 0;

      if (i > 0) {
        l = left[i - 1];
      }

      if (i < n - 1) {
        r = right[i + 1];
      }

      answer = Math.max(answer, l + 1);
      answer = Math.max(answer, r + 1);

      if (i > 0 && i < n - 1) {
        if (nums[i - 1] <= nums[i + 1]) {
          answer = Math.max(answer, l + 1 + r);
        }
      }
    }

    return Math.min(answer, n);
  }
}

