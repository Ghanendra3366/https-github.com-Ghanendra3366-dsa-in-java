class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int m = 1 << n;
        int[] p = new int[n];
        for (int[] e : edges) {
            p[e[1]] |= 1 << e[0];
        }
        int[] f = new int[m];
        Arrays.fill(f, -1);
        f[0] = 0;
        for (int s = 0; s < m; s++) {
            if (f[s] == -1) {
                continue;
            }
            int c = Integer.bitCount(s) + 1;
            for (int v = 0; v < n; v++) {
                if (((s >> v) & 1) == 0 && (s & p[v]) == p[v]) {
                    int t = s | (1 << v);
                    int val = f[s] + c * score[v];
                    if (val > f[t]) {
                        f[t] = val;
                    }
                }
            }
        }
        return f[m - 1];
    }
}
