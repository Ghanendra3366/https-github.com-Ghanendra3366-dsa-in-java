class Solution {
    public long maxProduct(int[] a) {
        long m1 = 0, m2 = 0;
        for (int v : a) {
            long x = Math.abs((long) v);
            if (x > m1) {
                m2 = m1;
                m1 = x;
            } else if (x > m2) {
                m2 = x;
            }
        }
        return 100000L * m1 * m2;
    }
}
