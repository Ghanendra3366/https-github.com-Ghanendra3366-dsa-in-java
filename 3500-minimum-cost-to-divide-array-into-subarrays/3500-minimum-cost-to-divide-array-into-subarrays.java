class Solution {
    public long minimumCost(int[] a, int[] b, int k) {
        int n = a.length;
        long[] s = new long[n + 1], c = new long[n + 1];
        for (int i = 0; i < n; i++) {
            s[i + 1] = s[i] + a[i];
            c[i + 1] = c[i] + b[i];
        }
        long[] f = new long[n + 1];
        int[] q = new int[n + 1];
        int h = 0, t = 0;
        q[t++] = 0;
        for (int i = 1; i <= n; i++) {
            long sl = s[i] + k;
            while (t - h >= 2) {
                int x = q[h], y = q[h + 1];
                if (f[y] - f[x] <= sl * (c[y] - c[x])) h++;
                else break;
            }
            int j = q[h];
            f[i] = f[j] + s[i] * (c[i] - c[j]) + (long) k * (c[n] - c[j]);
            while (t - h >= 2) {
                int x = q[t - 2], y = q[t - 1];
                if ((double) (f[y] - f[x]) * (c[i] - c[y]) >= (double) (f[i] - f[y]) * (c[y] - c[x])) t--;
                else break;
            }
            q[t++] = i;
        }
        return f[n];
    }
}
