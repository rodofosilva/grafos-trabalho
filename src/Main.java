public class Main {
    public static void main(String[] args) {

        Graph g = new Graph(false); // grafo não direcionado

        g.addEdge("A", "B", 5);
        g.addEdge("A", "C", 7);
        g.addEdge("B", "D", 3);
        g.addEdge("C", "D", 4);
        g.addEdge("D", "E", 6);

        g.printGraph();

        System.out.println("\n== Caminho mínimo A → E ==");
        DijkstraResult result = g.dijkstra("A", "E");

        System.out.println("Distância total: " + result.distance);
        System.out.println("Caminho: " + result.path);
    }
}
