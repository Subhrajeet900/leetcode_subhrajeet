
class Solution {

    int solve(int i, int n, int dp[]) {

        // Base condition
        if (i == n) {
            return 1;
        }

        if (i > n) {
            return 0;
        }

        if (dp[i] != -1) {
            return dp[i];
        }

        // Take 1 step
        int onestepway = solve(i + 1, n, dp);

        // Take 2 steps
        int twostepway = solve(i + 2, n, dp);

        return dp[i] = onestepway + twostepway;
    }

    public int climbStairs(int n) {

        int dp[] = new int[n + 1];

        for (int i = 0; i < n + 1; i++) {
            dp[i] = -1;
        }

        return solve(0, n, dp);
    }
}
