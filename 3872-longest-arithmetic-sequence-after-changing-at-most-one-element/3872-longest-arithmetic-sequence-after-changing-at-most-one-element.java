class Solution {
    public int longestArithmetic(int[] a) {
        int n = a.length;
        if (n <= 2) return n;
        int[] l = new int[n];
        int[] r = new int[n];
        Arrays.fill(l, 2);
        Arrays.fill(r, 2);
        l[0] = 1;
        r[n - 1] = 1;
        for (int i = 2; i < n; i++) {
            if (a[i] - a[i - 1] == a[i - 1] - a[i - 2]) {
                l[i] = l[i - 1] + 1;
            }
        }
        for (int i = n - 3; i >= 0; i--) {
            if (a[i + 1] - a[i] == a[i + 2] - a[i + 1]) {
                r[i] = r[i + 1] + 1;
            }
        }
        int m = Math.max(r[1] + 1, l[n - 2] + 1);
        for (int i = 1; i < n - 1; i++) {
            int p = i - 1;
            int q = i + 1;
            m = Math.max(m, Math.max(l[p] + 1, r[q] + 1));
            if ((a[q] - a[p]) % 2 == 0) {
                int d = (a[q] - a[p]) / 2;
                int c = 3;
                if (p > 0 && a[p] - a[p - 1] == d) c += l[p] - 1;
                if (q < n - 1 && a[q + 1] - a[q] == d) c += r[q] - 1;
                m = Math.max(m, c);
            }
        }
        return m;
    }
}
