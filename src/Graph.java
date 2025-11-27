import java.util.*;

public class Graph {

    private Map<String, List<Edge>> adjList;
    private boolean isDirected;

    public Graph(boolean isDirected) {
        this.isDirected = isDirected;
        this.adjList = new HashMap<>();
    }

    public void addVertex(String v) {
        adjList.putIfAbsent(v, new ArrayList<>());
    }

    public void addEdge(String origem, String destino, int peso) {
        addVertex(origem);
        addVertex(destino);

        adjList.get(origem).add(new Edge(destino, peso));

        if (!isDirected) {
            adjList.get(destino).add(new Edge(origem, peso));
        }
    }

    public void removeVertex(String v) {
        adjList.remove(v);
        for (List<Edge> edges : adjList.values()) {
            edges.removeIf(e -> e.dest.equals(v));
        }
    }

    public void removeEdge(String origem, String destino) {
        if (adjList.containsKey(origem)) {
            adjList.get(origem).removeIf(e -> e.dest.equals(destino));
        }
        if (!isDirected && adjList.containsKey(destino)) {
            adjList.get(destino).removeIf(e -> e.dest.equals(origem));
        }
    }

    public void printGraph() {
        System.out.println("=== GRAFO ===");
        for (String v : adjList.keySet()) {
            System.out.print(v + " -> ");
            for (Edge e : adjList.get(v)) {
                System.out.print(e.dest + "(" + e.weight + "), ");
            }
            System.out.println();
        }
    }

    public DijkstraResult dijkstra(String start, String end) {
        Map<String, Integer> dist = new HashMap<>();
        Map<String, String> prev = new HashMap<>();
        Set<String> visited = new HashSet<>();
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(n -> n.dist));

        for (String v : adjList.keySet()) {
            dist.put(v, Integer.MAX_VALUE);
        }

        dist.put(start, 0);
        pq.add(new Node(start, 0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();

            if (visited.contains(current.name))
                continue;

            visited.add(current.name);

            for (Edge edge : adjList.get(current.name)) {
                int newDist = dist.get(current.name) + edge.weight;

                if (newDist < dist.get(edge.dest)) {
                    dist.put(edge.dest, newDist);
                    prev.put(edge.dest, current.name);
                    pq.add(new Node(edge.dest, newDist));
                }
            }
        }

        List<String> path = new ArrayList<>();
        String cur = end;

        while (cur != null && prev.containsKey(cur)) {
            path.add(0, cur);
            cur = prev.get(cur);
        }
        path.add(0, start);

        return new DijkstraResult(dist.get(end), path);
    }

    class Edge {
        String dest;
        int weight;
        Edge(String d, int w) { dest = d; weight = w; }
    }

    class Node {
        String name;
        int dist;
        Node(String name, int dist) { this.name = name; this.dist = dist; }
    }
}

