class Solution {
    public long appealSum(String s) {
        long r = 0, c = 0;
        int[] p = new int[26];
        for (int i = 0; i < 26; i++) p[i] = -1;
        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            c += i - p[idx];
            r += c;
            p[idx] = i;
        }
        return r;
    }
}
