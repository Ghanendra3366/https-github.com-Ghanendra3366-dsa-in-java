class Solution {
    public int minLights(int[] a) {
        int n = a.length;
        int[] d = new int[n];
        for (int i = 0; i < n; i++) {
            int v = a[i];
            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);
                d[l]++;
                if (r + 1 < n) {
                    d[r + 1]--;
                }
            }
        }
        int s = 0, c = 0, r = 0;
        for (int x : d) {
            s += x;
            if (s == 0) {
                c++;
            } else {
                r += (c + 2) / 3;
                c = 0;
            }
        }
        r += (c + 2) / 3;
        return r;
    }
}
