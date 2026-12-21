
package smartcitynetwork;

import java.util.*;

public class EmergencyDispatch {

    private Graph graph;

    public EmergencyDispatch(Graph graph) {
        this.graph = graph;
    }

    // Find the nearest hospital using Dijkstra's algorithm
    public void findNearestHospital(String emergencyLocation) {

        int source = graph.findLocation(emergencyLocation);

        if (source == -1) {
            System.out.println("Emergency location not found!");
            return;
        }

        int n = graph.getLocationCount();

        double[] distance = new double[n];
        int[] parent = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(distance, Double.POSITIVE_INFINITY);
        Arrays.fill(parent, -1);

        distance[source] = 0;

        for (int count = 0; count < n; count++) {

            int u = -1;
            double minimum = Double.POSITIVE_INFINITY;

            for (int i = 0; i < n; i++) {
                if (!visited[i] && distance[i] < minimum) {
                    minimum = distance[i];
                    u = i;
                }
            }

            if (u == -1) {
                break;
            }

            visited[u] = true;

            for (Graph.Edge edge :
                    graph.getAdjacencyList().get(u)) {

                int v = edge.getDestination();
                double weight = edge.getDistance();

                if (!visited[v] &&
                        distance[u] + weight < distance[v]) {

                    distance[v] = distance[u] + weight;
                    parent[v] = u;
                }
            }
        }

        int nearestHospital = -1;
        double shortestDistance = Double.POSITIVE_INFINITY;

        // Find the closest hospital
        for (int i = 0; i < n; i++) {

            Location location = graph.getLocation(i);

            if (location.getType().equalsIgnoreCase("H")
                    && distance[i] < shortestDistance) {

                shortestDistance = distance[i];
                nearestHospital = i;
            }
        }

        if (nearestHospital == -1) {
            System.out.println("No reachable hospital found!");
            return;
        }

        System.out.println("\n======= EMERGENCY DISPATCH =======");

        System.out.println("Emergency location: "
                + graph.getLocation(source).getName());

        System.out.println("Nearest hospital: "
                + graph.getLocation(nearestHospital).getName());

        System.out.printf("Distance: %.2f km%n", shortestDistance);

        // Reconstruct route
        Stack<Integer> route = new Stack<>();

        int current = nearestHospital;

        while (current != -1) {
            route.push(current);
            current = parent[current];
        }

        System.out.print("Route: ");

        while (!route.isEmpty()) {

            int vertex = route.pop();

            System.out.print(
                    graph.getLocation(vertex).getName()
            );

            if (!route.isEmpty()) {
                System.out.print(" -> ");
            }
        }

        System.out.println();
        System.out.println("==================================");
    }

    // Close a road and calculate the new route
    public void closeRoad(String location1, String location2,
                          String emergencyLocation) {

        int a = graph.findLocation(location1);
        int b = graph.findLocation(location2);

        if (a == -1 || b == -1) {
            System.out.println("Invalid road locations!");
            return;
        }

        if (graph.findEdge(a, b) == null) {
            System.out.println("This road does not exist!");
            return;
        }

        boolean removed = graph.removeRoad(a, b);

        if (removed) {

            System.out.println("\nRoad closed successfully: "
                    + location1 + " -- " + location2);

            System.out.println("Calculating alternative route...");

            findNearestHospital(emergencyLocation);
        }
    }
}
