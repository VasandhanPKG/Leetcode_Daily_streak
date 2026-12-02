class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length();
        int n = text2.length();
        int dp[][] = new int[m][n];
        for (int[] row : dp)
            Arrays.fill(row, -1);
        return fun(text1, text2, dp, m - 1, n - 1);

    }

    public int fun(String text1, String text2, int[][] dp, int i, int j) {
        if (i < 0 || j < 0)
            return 0;

        if (dp[i][j] != -1)
            return dp[i][j];
        if (text1.charAt(i) == text2.charAt(j))
            return dp[i][j] = 1 + fun(text1, text2, dp, i - 1, j - 1);
        return dp[i][j] = Math.max(fun(text1, text2, dp, i, j - 1), fun(text1, text2, dp, i - 1, j));

    }
}