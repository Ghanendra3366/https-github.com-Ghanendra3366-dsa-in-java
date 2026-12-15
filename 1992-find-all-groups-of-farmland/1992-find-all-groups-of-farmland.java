class Solution {
    public int[][] findFarmland(int[][] g) {
        int m = g.length, n = g[0].length;
        List<int[]> res = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (g[i][j] == 1 && (i == 0 || g[i - 1][j] == 0) && (j == 0 || g[i][j - 1] == 0)) {
                    int r = i, c = j;
                    while (r + 1 < m && g[r + 1][j] == 1) r++;
                    while (c + 1 < n && g[r][c + 1] == 1) c++;
                    res.add(new int[]{i, j, r, c});
                }
            }
        }
        return res.toArray(new int[0][]);
    }
}
