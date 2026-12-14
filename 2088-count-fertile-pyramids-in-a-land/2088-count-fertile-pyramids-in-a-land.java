class Solution {
    public int countPyramids(int[][] grid) {
        return count(grid, true) + count(grid, false);
    }

    private int count(int[][] grid, boolean upright) {
        int m = grid.length, n = grid[0].length;
        int[] prev = new int[n];
        int total = 0;

        for (int k = 0; k < m; k++) {
            int i = upright ? m - 1 - k : k;
            int[] cur = new int[n];

            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) continue;
                cur[j] = 1;

                // prev[j] > 0 means the middle cell is fertile
                if (j > 0 && j < n - 1 && prev[j] > 0) {
                    cur[j] = Math.min(prev[j - 1], prev[j + 1]) + 1;
                }
                total += cur[j] - 1;
            }
            prev = cur;
        }
        return total;
    }
}