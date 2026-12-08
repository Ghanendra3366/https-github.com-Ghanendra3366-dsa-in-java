class Solution {
    public int minimumAverageDifference(int[] a) {
        int n = a.length;
        long t = 0;
        for (int x : a) t += x;
        long p = 0;
        long m = Long.MAX_VALUE;
        int r = 0;
        for (int i = 0; i < n; i++) {
            p += a[i];
            long l = p / (i + 1);
            long g = (i == n - 1) ? 0 : (t - p) / (n - i - 1);
            long d = Math.abs(l - g);
            if (d < m) {
                m = d;
                r = i;
            }
        }
        return r;
    }
}
