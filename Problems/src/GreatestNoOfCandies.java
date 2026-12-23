import java.util.ArrayList;
import java.util.List;

public class GreatestNoOfCandies {
  public static void main(String[] args) {
    int[] candies = {2, 3, 5, 1, 3};
    int extraCandies = 3;
    System.out.println(kidsWithCandies(candies, extraCandies));
  }

  static List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
    ArrayList<Boolean> result = new ArrayList<>();
    for (int i = 0; i < candies.length; i++) {
      int total = candies[i] + extraCandies;

      int max = 0;
      for (int j = 0; j < candies.length; j++) {
        if (candies[j] > max) {
          max = candies[j];
        }
      }

      if (total >= max) {
        result.add(true);
      }else {
        result.add(false);
      }
    }
    return result;
  }
}
