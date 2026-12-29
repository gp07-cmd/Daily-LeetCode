import java.util.*;
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score){
        int[] prerequisites = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prerequisites[v] |= (1 << u);
        }
        int total = 1 << n;
        long[] dp = new long[total];
        Arrays.fill(dp, Long.MIN_VALUE);
        dp[0] = 0;
        for (int mask = 0; mask < total; mask++) {
            if (dp[mask] == Long.MIN_VALUE) {
                continue;
            }
            int position = Integer.bitCount(mask) + 1;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    continue;
                }
                if ((prerequisites[i] & mask) == prerequisites[i]) {
                    int newMask = mask | (1 << i);
                    long profit = dp[mask] + (long) score[i] * position;
                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }
        return (int) dp[total - 1];
    }
}