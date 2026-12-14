class Solution {
    public int countPyramids(int[][] g) {
        return f(g) + f(r(g));
    }
    private int f(int[][] g) {
        int m = g.length, n = g[0].length, s = 0;
        int[][] d = new int[m][n];
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (g[i][j] == 1) {
                    if (i == m - 1 || j == 0 || j == n - 1) {
                        d[i][j] = 1;
                    } else {
                        d[i][j] = 1 + Math.min(d[i + 1][j - 1], Math.min(d[i + 1][j], d[i + 1][j + 1]));
                    }
                    s += d[i][j] - 1;
                }
            }
        }
        return s;
    }
    private int[][] r(int[][] g) {
        int m = g.length, n = g[0].length;
        int[][] v = new int[m][n];
        for (int i = 0; i < m; i++) {
            v[i] = g[m - 1 - i];
        }
        return v;
    }
}
