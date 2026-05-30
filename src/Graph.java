import java.util.*;

public class Graph {
    private List<List<Integer>> adjList;
    private boolean[] visited;

    public Graph(int vertices) {
        adjList = new ArrayList<>(vertices);
        for (int i = 0; i < vertices; i++) {
            adjList.add(new ArrayList<>());
        }
        visited = new boolean[vertices];
    }

    public void addEdge(int u, int v) {
        adjList.get(u).add(v);
        adjList.get(v).add(u);
    }

    public void dfs(int v) {
        visited[v] = true;
        System.out.print(v + " ");
        for (int neighbor : adjList.get(v)) {
            if (!visited[neighbor]) {
                dfs(neighbor);
            }
        }
    }

    public int countConnectedComponents() {
        Arrays.fill(visited, false);
        int count = 0;
        for (int i = 0; i < visited.length; i++) {
            if (!visited[i]) {
                dfs(i);
                count++;
            }
        }
        return count;
    }

    public void bfs(int start) {
        boolean[] visitedBFS = new boolean[adjList.size()];
        Queue<Integer> queue = new LinkedList<>();

        visitedBFS[start] = true;
        queue.add(start);

        while (!queue.isEmpty()) {
            int v = queue.poll();
            System.out.print(v + " ");

            for (int neighbor : adjList.get(v)) {
                if (!visitedBFS[neighbor]) {
                    visitedBFS[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
    }

    public void findShortestPath(int start, int target) {
        boolean[] visited = new boolean[adjList.size()];
        int[] parent = new int[adjList.size()];
        Arrays.fill(parent, -1);
        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        while (!queue.isEmpty()) {
            int v = queue.poll();
            if (v == target) break;

            for (int neighbor : adjList.get(v)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    parent[neighbor] = v;
                    queue.add(neighbor);
                }
            }
        }

        List<Integer> path = new ArrayList<>();
        for (int at = target; at != -1; at = parent[at]) {
            path.add(at);
        }
        Collections.reverse(path);
        System.out.println("Довжина шляху: " + (path.size() - 1) + " ребер.");
        System.out.println("Шлях: " + path);
    }
}