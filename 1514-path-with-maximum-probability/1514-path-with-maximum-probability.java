import java.util.*;
class Solution {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        List<double[]>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            double prob = succProb[i];
            graph[u].add(new double[]{v, prob});
            graph[v].add(new double[]{u, prob});
        }
        double[] maxProb = new double[n];
        maxProb[start_node] = 1.0;
        PriorityQueue<double[]> pq = new PriorityQueue<>((a, b) -> Double.compare(b[1], a[1]));
        pq.offer(new double[]{start_node, 1.0});
        while (!pq.isEmpty()) {
            double[] curr = pq.poll();
            int u = (int) curr[0];
            double currProb = curr[1];
            if (u == end_node) {
                return currProb;
            }
            if (currProb < maxProb[u]) {
                continue;
            }
            for (double[] edge : graph[u]) {
                int v = (int) edge[0];
                double nextProb = currProb * edge[1];
                if (nextProb > maxProb[v]) {
                    maxProb[v] = nextProb;
                    pq.offer(new double[]{v, nextProb});
                }
            }
        }
        return 0.0;
    }
}