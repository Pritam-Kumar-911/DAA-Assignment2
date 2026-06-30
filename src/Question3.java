import java.util.*;

public class Question3 {

    static final int V = 9;

    public static void main(String[] args) {
        int[][] graph = new int[V][V]; // adjacency matrix, 0 = no edge

        addEdge(graph, 0, 1, 4);
        addEdge(graph, 0, 7, 8);
        addEdge(graph, 1, 2, 8);
        addEdge(graph, 1, 7, 11);
        addEdge(graph, 2, 3, 7);
        addEdge(graph, 2, 8, 2);
        addEdge(graph, 2, 5, 4);
        addEdge(graph, 3, 4, 9);
        addEdge(graph, 3, 5, 14);
        addEdge(graph, 4, 5, 10);
        addEdge(graph, 5, 6, 2);
        addEdge(graph, 6, 7, 1);
        addEdge(graph, 6, 8, 6);
        addEdge(graph, 7, 8, 7);

        dijkstra(graph, 0);
    }

    static void addEdge(int[][] graph, int u, int v, int w) {
        graph[u][v] = w;
        graph[v][u] = w; // undirected
    }

    static void dijkstra(int[][] graph, int src) {
        int[] dist = new int[V];
        int[] parent = new int[V]; // for building the shortest path tree
        boolean[] visited = new boolean[V];

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        dist[src] = 0;

        for (int count = 0; count < V - 1; count++) {
            int u = minDistance(dist, visited);
            visited[u] = true;

            for (int v = 0; v < V; v++) {
                if (!visited[v] && graph[u][v] != 0 &&
                        dist[u] != Integer.MAX_VALUE &&
                        dist[u] + graph[u][v] < dist[v]) {
                    dist[v] = dist[u] + graph[u][v];
                    parent[v] = u;
                }
            }
        }

        printSolution(dist, parent, src);
    }

    static int minDistance(int[] dist, boolean[] visited) {
        int min = Integer.MAX_VALUE, minIndex = -1;
        for (int v = 0; v < V; v++) {
            if (!visited[v] && dist[v] <= min) {
                min = dist[v];
                minIndex = v;
            }
        }
        return minIndex;
    }

    static void printSolution(int[] dist, int[] parent, int src) {

        System.out.println("\n--- Shortest Path Tree (parent -> child edges) ---");
        for (int i = 0; i < V; i++) {
            if (parent[i] != -1) {
                System.out.println(parent[i] + " -> " + i + "  (weight = " + (dist[i] - dist[parent[i]]) + ")");
            }
        }
    }

    static void printPath(int[] parent, int v) {
        if (parent[v] == -1) {
            System.out.print(v);
            return;
        }
        printPath(parent, parent[v]);
        System.out.print(" -> " + v);
    }
}