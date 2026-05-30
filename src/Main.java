public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph(7);

        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(1, 4);
        graph.addEdge(2, 5);
        graph.addEdge(2, 6);

        System.out.println("=== Завдання 2: Обхід у глибину (DFS) ===");
        System.out.print("Порядок відвідування вершин: ");
        graph.dfs(0);
        System.out.println();
        System.out.println("Кількість зв'язних компонент: " + graph.countConnectedComponents());

        System.out.println("\n=== Завдання 3: Обхід у ширину (BFS) ===");
        System.out.print("Порядок відвідування вершин: ");
        graph.bfs(0);
        System.out.println();

        System.out.println("\n=== Пошук найкоротшого шляху (BFS) ===");
        graph.findShortestPath(0, 6);
    }
}
