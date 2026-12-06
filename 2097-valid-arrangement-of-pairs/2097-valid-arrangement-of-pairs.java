class Solution {
    public int[][] validArrangement(int[][] pairs) {

        HashMap<Integer, Stack<Integer>> graph = new HashMap<>();
        HashMap<Integer, Integer> degree = new HashMap<>();

        // Build graph and calculate outdegree - indegree
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new Stack<>()).push(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        Stack<Integer> stack = new Stack<>();
        stack.push(start);

        int[][] ans = new int[pairs.length][2];
        int index = pairs.length - 1;

        // Hierholzer's Algorithm
        while (!stack.isEmpty()) {
            int curr = stack.peek();

            if (graph.containsKey(curr) && !graph.get(curr).isEmpty()) {
                stack.push(graph.get(curr).pop());
            } else {
                int end = stack.pop();

                if (!stack.isEmpty()) {
                    ans[index][0] = stack.peek();
                    ans[index][1] = end;
                    index--;
                }
            }
        }

        return ans;
    }
}