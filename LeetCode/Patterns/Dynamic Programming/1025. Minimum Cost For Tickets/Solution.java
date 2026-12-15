
class Solution {
    public int solve(int i, int[] days, int[] costs, int[] dp) {

        // Base case: no travel days left
        if (i >= days.length) {
            return 0;
        }

        // Already calculated
        if (dp[i] != -1) {
            return dp[i];
        }

        // Option 1: Buy a 1-day pass
        int j = i;
        int lastDay = days[i] + 1 - 1;

        while (j < days.length && days[j] <= lastDay) {
            j++;
        }

        int oneDay = costs[0] + solve(j, days, costs, dp);


        // Option 2: Buy a 7-day pass
        j = i;
        lastDay = days[i] + 7 - 1;

        while (j < days.length && days[j] <= lastDay) {
            j++;
        }

        int sevenDay = costs[1] + solve(j, days, costs, dp);


        // Option 3: Buy a 30-day pass
        j = i;
        lastDay = days[i] + 30 - 1;

        while (j < days.length && days[j] <= lastDay) {
            j++;
        }

        int thirtyDay = costs[2] + solve(j, days, costs, dp);


        // Choose the minimum cost
        return dp[i] = Math.min(oneDay,
                       Math.min(sevenDay, thirtyDay));
    }

    public int mincostTickets(int[] days, int[] costs) {
        int[] dp = new int[days.length];
        Arrays.fill(dp, -1);

        return solve(0, days, costs, dp);
    }
}
