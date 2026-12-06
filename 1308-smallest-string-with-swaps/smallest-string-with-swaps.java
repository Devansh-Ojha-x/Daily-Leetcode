class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (List<Integer> p : pairs) {
            adj.get(p.get(0)).add(p.get(1));
            adj.get(p.get(1)).add(p.get(0));
        }

        boolean[] visited = new boolean[n];
        char[] res = new char[n];

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                List<Integer> indices = new ArrayList<>();
                List<Character> chars = new ArrayList<>();
                dfs(i, s, adj, visited, indices, chars);

                Collections.sort(indices);
                Collections.sort(chars);

                for (int j = 0; j < indices.size(); j++) {
                    res[indices.get(j)] = chars.get(j);
                }
            }
        }

        return new String(res);
    }

    private void dfs(int node, String s, List<List<Integer>> adj, boolean[] visited,
                     List<Integer> indices, List<Character> chars) {
        visited[node] = true;
        indices.add(node);
        chars.add(s.charAt(node));
        for (int next : adj.get(node)) {
            if (!visited[next]) {
                dfs(next, s, adj, visited, indices, chars);
            }
        }
    }
}