
package smartcitynetwork;

import java.util.*;

public class Traversal {

    private Graph graph;

    public Traversal(Graph graph) {
        this.graph = graph;
    }

    // BREADTH FIRST SEARCH
    public void BFS(String startName) {

        int start = graph.findLocation(startName);

        if (start == -1) {
            System.out.println("Location not found!");
            return;
        }

        boolean[] visited =
                new boolean[graph.getLocationCount()];

        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        System.out.println("\n========== BFS ==========");

        while (!queue.isEmpty()) {

            int current = queue.poll();

            System.out.print(
                    graph.getLocation(current).getName() + " -> "
            );

            for (Graph.Edge edge :
                    graph.getAdjacencyList().get(current)) {

                int next = edge.getDestination();

                if (!visited[next]) {
                    visited[next] = true;
                    queue.add(next);
                }
            }
        }

        System.out.println("END");
    }

    // DEPTH FIRST SEARCH
    public void DFS(String startName) {

        int start = graph.findLocation(startName);

        if (start == -1) {
            System.out.println("Location not found!");
            return;
        }

        boolean[] visited =
                new boolean[graph.getLocationCount()];

        System.out.println("\n========== DFS ==========");

        DFSRecursive(start, visited);

        System.out.println("END");
    }

    // Recursive DFS helper
    private void DFSRecursive(
            int current, boolean[] visited) {

        visited[current] = true;

        System.out.print(
                graph.getLocation(current).getName() + " -> "
        );

        for (Graph.Edge edge :
                graph.getAdjacencyList().get(current)) {

            int next = edge.getDestination();

            if (!visited[next]) {
                DFSRecursive(next, visited);
            }
        }
    }

    // CHECK GRAPH CONNECTIVITY
    public boolean isConnected() {

        int total = graph.getLocationCount();

        if (total == 0) {
            return false;
        }

        boolean[] visited = new boolean[total];

        Queue<Integer> queue = new LinkedList<>();

        visited[0] = true;
        queue.add(0);

        int count = 0;

        while (!queue.isEmpty()) {

            int current = queue.poll();
            count++;

            for (Graph.Edge edge :
                    graph.getAdjacencyList().get(current)) {

                int next = edge.getDestination();

                if (!visited[next]) {
                    visited[next] = true;
                    queue.add(next);
                }
            }
        }

        return count == total;
    }

    // FIND MINIMUM NUMBER OF ROADS
    public int minimumRoads(
            String sourceName, String destinationName) {

        int source = graph.findLocation(sourceName);
        int destination = graph.findLocation(destinationName);

        if (source == -1 || destination == -1) {
            return -1;
        }

        boolean[] visited =
                new boolean[graph.getLocationCount()];

        int[] distance =
                new int[graph.getLocationCount()];

        Arrays.fill(distance, -1);

        Queue<Integer> queue = new LinkedList<>();

        queue.add(source);
        visited[source] = true;
        distance[source] = 0;

        while (!queue.isEmpty()) {

            int current = queue.poll();

            if (current == destination) {
                return distance[current];
            }

            for (Graph.Edge edge :
                    graph.getAdjacencyList().get(current)) {

                int next = edge.getDestination();

                if (!visited[next]) {

                    visited[next] = true;

                    distance[next] =
                            distance[current] + 1;

                    queue.add(next);
                }
            }
        }

        return -1;
    }
}
