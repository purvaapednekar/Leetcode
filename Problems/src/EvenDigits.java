public class EvenDigits {
//  https://leetcode.com/problems/find-numbers-with-even-number-of-digits/
  public static void main(String[] args) {
    int[] nums = {18, 124, 9, 1764, 98, 1};
    int ans = findNums(nums);
    System.out.println(ans);
  }

  static int findNums(int[] nums) {
    int count = 0;
    for(int num : nums) {
      if (even(num)) {
        count++;
      }
    }
    return count;
  }

  static boolean even(int num){
    if (num < 0) {
      num *= -1;
    }

//   int count = 0;

//    while(num > 0){
//      count++;
//      num /= 10;
//    }

    int count = (int)(Math.log10(num) + 1);
    if (count %  2 == 0) {
      return true;

    }
    return false;
  }
}


