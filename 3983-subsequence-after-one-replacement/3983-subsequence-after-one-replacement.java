class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        if (n > m) return false;
        int[] p = new int[n], x = new int[n];
        Arrays.fill(p, m);
        Arrays.fill(x, -1);
        for (int i = 0, j = 0; i < n && j < m; j++) {
            if (s.charAt(i) == t.charAt(j)) p[i++] = j;
        }
        for (int i = n - 1, j = m - 1; i >= 0 && j >= 0; j--) {
            if (s.charAt(i) == t.charAt(j)) x[i--] = j;
        }
        for (int i = 0; i < n; i++) {
            int l = (i == 0) ? -1 : p[i - 1];
            int r = (i == n - 1) ? m : x[i + 1];
            if (l + 1 < r) return true;
        }
        return false;
    }
}
