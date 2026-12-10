class Solution {
    public int[] arrayChange(int[] a, int[][] b) {
        Map<Integer, Integer> m = new HashMap<>();
        for (int i = 0; i < a.length; i++) {
            m.put(a[i], i);
        }
        for (int[] r : b) {
            int idx = m.get(r[0]);
            a[idx] = r[1];
            m.remove(r[0]);
            m.put(r[1], idx);
        }
        return a;
    }
}
