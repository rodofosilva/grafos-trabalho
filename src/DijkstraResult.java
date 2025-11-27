import java.util.List;

public class DijkstraResult {
    public int distance;
    public List<String> path;

    public DijkstraResult(int distance, List<String> path) {
        this.distance = distance;
        this.path = path;
    }
}
