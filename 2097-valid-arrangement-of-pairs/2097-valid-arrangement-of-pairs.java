class Solution {
    Map<Integer, Deque<Integer>> adj = new HashMap<>();
    List<int[]> res = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Integer> deg = new HashMap<>();
        for (int[] p : pairs) {
            adj.computeIfAbsent(p[0], k -> new ArrayDeque<>()).add(p[1]);
            deg.merge(p[0], 1, Integer::sum);
            deg.merge(p[1], -1, Integer::sum);
        }

        int start = pairs[0][0];
        for (var e : deg.entrySet()) {
            if (e.getValue() == 1) {
                start = e.getKey();
                break;
            }
        }

        dfs(start);
        Collections.reverse(res);
        return res.toArray(new int[0][]);
    }

    private void dfs(int u) {
        Deque<Integer> nexts = adj.get(u);
        while (nexts != null && !nexts.isEmpty()) {
            int v = nexts.poll();
            dfs(v);
            res.add(new int[]{u, v});
        }
    }
}