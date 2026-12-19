class Solution {
    public int deleteAndEarn(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int max = 0;

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
            max = Math.max(num, max);
        }

        int[] dp = new int[max + 1];

        dp[0] = 0;

        for (int i = 1; i <= max; i++) {
            int points = i * map.getOrDefault(i, 0);

            int take = points + (i >= 2 ? dp[i - 2] : 0);
            int skip = dp[i - 1];

            dp[i] = Math.max(take, skip);
        }

        return dp[max];
    }
}