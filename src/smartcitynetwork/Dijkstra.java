
package smartcitynetwork;

import java.util.*;

public class Dijkstra {

    private Graph graph;

    public Dijkstra(Graph graph) {
        this.graph = graph;
    }

    public void findShortestPath(
            String sourceName, String destinationName) {

        int source = graph.findLocation(sourceName);
        int destination = graph.findLocation(destinationName);

        if (source == -1 || destination == -1) {
            System.out.println("Invalid location!");
            return;
        }

        int n = graph.getLocationCount();

        double[] distance = new double[n];
        int[] previous = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(distance, Double.POSITIVE_INFINITY);
        Arrays.fill(previous, -1);

        distance[source] = 0;

        for (int count = 0; count < n; count++) {

            int current = -1;
            double minimum = Double.POSITIVE_INFINITY;

            for (int i = 0; i < n; i++) {

                if (!visited[i] && distance[i] < minimum) {
                    minimum = distance[i];
                    current = i;
                }
            }

            if (current == -1) {
                break;
            }

            visited[current] = true;

            if (current == destination) {
                break;
            }

            for (Graph.Edge edge :
                    graph.getAdjacencyList().get(current)) {

                int next = edge.getDestination();

                if (!visited[next]) {

                    double newDistance =
                            distance[current] + edge.getDistance();

                    if (newDistance < distance[next]) {

                        distance[next] = newDistance;
                        previous[next] = current;
                    }
                }
            }
        }

        if (distance[destination] == Double.POSITIVE_INFINITY) {
            System.out.println("No route available!");
            return;
        }

        Stack<Integer> path = new Stack<>();

        int current = destination;

        while (current != -1) {
            path.push(current);
            current = previous[current];
        }

        System.out.println("\n========== SHORTEST ROUTE ==========");

        while (!path.isEmpty()) {

            System.out.print(
                    graph.getLocation(path.pop()).getName()
            );

            if (!path.isEmpty()) {
                System.out.print(" -> ");
            }
        }

        System.out.printf(
                "%nTotal Distance: %.2f km%n",
                distance[destination]
        );

        System.out.println("====================================");
    }
}
