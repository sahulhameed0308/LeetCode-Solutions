class Solution {
    public int trapRainWater(int[][] heightMap) {
        int m = heightMap.length;
        int n = heightMap[0].length;
        if (m <= 2 || n <= 2) return 0;
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[2] - b[2]);
        boolean[][] visited = new boolean[m][n];
        // Add left and right boundary columns
        for (int r = 0; r < m; r++) {
            minHeap.offer(new int[]{r, 0, heightMap[r][0]});
            minHeap.offer(new int[]{r, n - 1, heightMap[r][n - 1]});
            visited[r][0] = true;
            visited[r][n - 1] = true;
        }
        // Add top and bottom boundary rows
        for (int c = 1; c < n - 1; c++) {
            minHeap.offer(new int[]{0, c, heightMap[0][c]});
            minHeap.offer(new int[]{m - 1, c, heightMap[m - 1][c]});
            visited[0][c] = true;
            visited[m - 1][c] = true;
        }
        int water = 0;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!minHeap.isEmpty()) {
            int[] curr = minHeap.poll();
            int r = curr[0], c = curr[1], h = curr[2];
            for (int[] d : dirs) {
                int nr = r + d[0];
                int nc = c + d[1];
                if (nr >= 0 && nr < m && nc >= 0 && nc < n && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    if (heightMap[nr][nc] < h) {
                        water += h - heightMap[nr][nc];
                    }
                    minHeap.offer(new int[]{nr, nc, Math.max(h, heightMap[nr][nc])});
                }
            }
        }
        return water;
    }
}