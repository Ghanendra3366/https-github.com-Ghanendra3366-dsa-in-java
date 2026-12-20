class Solution {
    public long subArrayRanges(int[] a) {
        int n = a.length;
        long r = 0;
        int[] s = new int[n + 1];
        int t = -1;
        for (int i = 0; i <= n; i++) {
            while (t != -1 && (i == n || a[s[t]] >= a[i])) {
                int m = s[t--];
                int l = t == -1 ? -1 : s[t];
                r -= (long) a[m] * (m - l) * (i - m);
            }
            s[++t] = i;
        }
        t = -1;
        for (int i = 0; i <= n; i++) {
            while (t != -1 && (i == n || a[s[t]] <= a[i])) {
                int m = s[t--];
                int l = t == -1 ? -1 : s[t];
                r += (long) a[m] * (m - l) * (i - m);
            }
            s[++t] = i;
        }
        return r;
    }
}
