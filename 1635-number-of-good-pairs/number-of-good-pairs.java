import java.util.HashMap;
import java.util.Map;

class Solution {
    public int numIdenticalPairs(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        int goodPairs = 0;

        for (int num : nums) {
            int count = freq.getOrDefault(num, 0);
            goodPairs += count;
            freq.put(num, count + 1);
        }

        return goodPairs;
    }
}