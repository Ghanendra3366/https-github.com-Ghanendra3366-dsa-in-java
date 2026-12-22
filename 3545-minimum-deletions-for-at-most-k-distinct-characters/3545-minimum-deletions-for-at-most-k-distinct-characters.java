class Solution {
    public int minDeletion(String s, int k) {
        int[] f = new int[26];
        for (char c : s.toCharArray()) f[c - 'a']++;
        java.util.Arrays.sort(f);
        int r = 0;
        for (int i = 0; i + k < 26; i++) r += f[i];
        return r;
    }
}
