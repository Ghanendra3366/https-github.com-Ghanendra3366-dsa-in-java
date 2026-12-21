class Solution {
    Boolean[][][] dp;
    String a, b;
    int m, n;
    public boolean possiblyEquals(String s1, String s2) {
        a = s1;
        b = s2;
        m = a.length();
        n = b.length();
        dp = new Boolean[m + 1][n + 1][2000];
        return dfs(0, 0, 0);
    }
    boolean dfs(int i, int j, int d) {
        if (i == m && j == n) return d == 0;
        if (dp[i][j][d + 1000] != null) return dp[i][j][d + 1000];
        if (i < m && Character.isDigit(a.charAt(i))) {
            int v = 0;
            for (int k = i; k < m && Character.isDigit(a.charAt(k)); k++) {
                v = v * 10 + (a.charAt(k) - '0');
                if (dfs(k + 1, j, d + v)) return dp[i][j][d + 1000] = true;
            }
            return dp[i][j][d + 1000] = false;
        }
        if (j < n && Character.isDigit(b.charAt(j))) {
            int v = 0;
            for (int k = j; k < n && Character.isDigit(b.charAt(k)); k++) {
                v = v * 10 + (b.charAt(k) - '0');
                if (dfs(i, k + 1, d - v)) return dp[i][j][d + 1000] = true;
            }
            return dp[i][j][d + 1000] = false;
        }
        if (d > 0) {
            if (j < n && dfs(i, j + 1, d - 1)) return dp[i][j][d + 1000] = true;
        } else if (d < 0) {
            if (i < m && dfs(i + 1, j, d + 1)) return dp[i][j][d + 1000] = true;
        } else {
            if (i < m && j < n && a.charAt(i) == b.charAt(j) && dfs(i + 1, j + 1, 0)) {
                return dp[i][j][d + 1000] = true;
            }
        }
        return dp[i][j][d + 1000] = false;
    }
}
