import java.util.*;

public class Question1 {

    static final int V = 7;
    static String[] names = {"A", "B", "C", "D", "E", "F", "G"};
    static int[][] lastResidual;

    public static void main(String[] args) {
        int[][] capacity = new int[V][V];

        addEdge(capacity, "A", "D", 3);
        addEdge(capacity, "A", "B", 3);
        addEdge(capacity, "B", "C", 4);
        addEdge(capacity, "C", "A", 3);
        addEdge(capacity, "C", "D", 1);
        addEdge(capacity, "C", "E", 2);
        addEdge(capacity, "D", "F", 6);
        addEdge(capacity, "D", "E", 2);
        addEdge(capacity, "E", "B", 1);
        addEdge(capacity, "E", "G", 1);
        addEdge(capacity, "F", "G", 9);

        int source = idx("A");
        int sink = idx("G");

        int maxFlow = edmondsKarp(capacity, source, sink);

        System.out.println("Maximum Flow from A to G = " + maxFlow);
        System.out.println();
        findMinCut(capacity, source);
    }

    static int idx(String name) {
        for (int i = 0; i < V; i++) if (names[i].equals(name)) return i;
        return -1;
    }

    static void addEdge(int[][] capacity, String u, String v, int cap) {
        capacity[idx(u)][idx(v)] = cap;
    }

    static boolean bfs(int[][] residual, int s, int t, int[] parent) {
        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();
        queue.add(s);
        visited[s] = true;
        parent[s] = -1;

        while (!queue.isEmpty()) {
            int u = queue.poll();
            for (int v = 0; v < V; v++) {
                if (!visited[v] && residual[u][v] > 0) {
                    queue.add(v);
                    visited[v] = true;
                    parent[v] = u;
                    if (v == t) return true;
                }
            }
        }
        return false;
    }

    static int edmondsKarp(int[][] capacity, int s, int t) {
        int[][] residual = new int[V][V];
        for (int i = 0; i < V; i++)
            residual[i] = capacity[i].clone();

        int[] parent = new int[V];
        int maxFlow = 0;
        int pathNum = 1;

        while (bfs(residual, s, t, parent)) {
            int pathFlow = Integer.MAX_VALUE;
            List<Integer> path = new ArrayList<>();
            for (int v = t; v != s; v = parent[v]) {
                int u = parent[v];
                pathFlow = Math.min(pathFlow, residual[u][v]);
                path.add(v);
            }
            path.add(s);
            Collections.reverse(path);

            for (int v = t; v != s; v = parent[v]) {
                int u = parent[v];
                residual[u][v] -= pathFlow;
                residual[v][u] += pathFlow;
            }

            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < path.size(); i++) {
                sb.append(names[path.get(i)]);
                if (i != path.size() - 1) sb.append(" -> ");
            }
            pathNum++;

            maxFlow += pathFlow;
        }

        lastResidual = residual;
        return maxFlow;
    }

    static void findMinCut(int[][] capacity, int s) {
        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();
        queue.add(s);
        visited[s] = true;

        while (!queue.isEmpty()) {
            int u = queue.poll();
            for (int v = 0; v < V; v++) {
                if (!visited[v] && lastResidual[u][v] > 0) {
                    visited[v] = true;
                    queue.add(v);
                }
            }
        }

        System.out.println("Minimum Cut Edges:");
        int total = 0;
        for (int u = 0; u < V; u++) {
            for (int v = 0; v < V; v++) {
                if (visited[u] && !visited[v] && capacity[u][v] > 0) {
                    System.out.println("  " + names[u] + " -> " + names[v] +
                            "  (capacity = " + capacity[u][v] + ")");
                    total += capacity[u][v];
                }
            }
        }
        System.out.println("Total Min-Cut Capacity = " + total);
    }
}