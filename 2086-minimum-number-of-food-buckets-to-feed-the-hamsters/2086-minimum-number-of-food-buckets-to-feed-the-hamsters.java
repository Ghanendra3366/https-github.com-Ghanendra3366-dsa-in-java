class Solution {
    public int minimumBuckets(String s) {
        int n = s.length(), c = 0;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == 'H') {
                if (i + 1 < n && s.charAt(i + 1) == '.') {
                    c++;
                    i += 2;
                } else if (i > 0 && s.charAt(i - 1) == '.') {
                    c++;
                } else {
                    return -1;
                }
            }
        }
        return c;
    }
}
