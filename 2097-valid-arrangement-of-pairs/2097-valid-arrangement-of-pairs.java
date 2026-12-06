class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, List<Integer>> g = new HashMap<>();
        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        for (int[] p : pairs) {
            g.computeIfAbsent(p[0], k -> new ArrayList<>()).add(p[1]);
            out.put(p[0], out.getOrDefault(p[0], 0) + 1);
            in.put(p[1], in.getOrDefault(p[1], 0) + 1);
        }

        int st = pairs[0][0];

        for (int x : out.keySet()) {
            if (out.get(x) - in.getOrDefault(x, 0) == 1) {
                st = x;
                break;
            }
        }

        Stack<Integer> s = new Stack<>();
        List<Integer> ans = new ArrayList<>();

        s.push(st);

        while (!s.isEmpty()) {
            int x = s.peek();

            if (g.containsKey(x) && !g.get(x).isEmpty()) {
                s.push(g.get(x).remove(g.get(x).size() - 1));
            } else {
                ans.add(s.pop());
            }
        }

        int n = ans.size();
        int[][] res = new int[n - 1][2];

        for (int i = 0; i < n - 1; i++) {
            res[i][0] = ans.get(n - 1 - i);
            res[i][1] = ans.get(n - 2 - i);
        }

        return res;
    }
}