class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        boolean[] ans = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int rootU = find(parent, requests[i][0]);
            int rootV = find(parent, requests[i][1]);
            if (rootU == rootV) {
                ans[i] = true;
                continue;
            }
            boolean canBeFriends = true;
            for (int[] res : restrictions) {
                int rootX = find(parent, res[0]);
                int rootY = find(parent, res[1]);
                if ((rootU == rootX && rootV == rootY) || (rootU == rootY && rootV == rootX)) {
                    canBeFriends = false;
                    break;
                }
            }
            if (canBeFriends) {
                parent[rootU] = rootV; 
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }
        return ans;
    }
    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]); 
        }
        return parent[x];
    }
}
