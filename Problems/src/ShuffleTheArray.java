import java.util.Arrays;

public class ShuffleTheArray {
  public static void main(String[] args) {
    int[] arr = {2, 5, 1, 3, 4, 7};
    System.out.println(Arrays.toString(shuffle(arr, 3)));
  }

  static int[] shuffle(int[] arr, int n){
    int[] res = new int[2 * n];

    for (int i = 0; i < n; i++) {
      res[2 * i] = arr[i];
      res[2 * i + 1] = arr[i + n];
    }
    return res;
  }
}
