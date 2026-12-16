class Solution {
    public int longestSubarray(int[] a) {
        int n = a.length, m = 1, p = 0, l = 0;
        while (l < n) {
            int r = l;
            while (r + 1 < n && a[r] <= a[r + 1]) {
                r++;
            }
            int c = r - l + 1;
            m = Math.max(m, Math.min(n, c + 1));
            if (l > 0 && (p == 1 || c == 1 || a[l - 2] <= a[l] || a[l - 1] <= a[l + 1])) {
                m = Math.max(m, p + c);
            }
            p = c;
            l = r + 1;
        }
        return m;
    }
}
