
package smartcitynetwork;

public class FloydWarshall {

    private Graph graph;
    private double[][] distance;
    private int[][] next;

    private static final double INF = Double.POSITIVE_INFINITY;

    public FloydWarshall(Graph graph) {
        this.graph = graph;
        calculateShortestPaths();
    }

    // Floyd-Warshall algorithm
    private void calculateShortestPaths() {

        int n = graph.getLocationCount();

        distance = new double[n][n];
        next = new int[n][n];

        double[][] matrix = graph.getAdjacencyMatrix();

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                distance[i][j] = matrix[i][j];

                if (i == j) {
                    distance[i][j] = 0;
                    next[i][j] = i;
                } else if (matrix[i][j] != INF) {
                    next[i][j] = j;
                } else {
                    next[i][j] = -1;
                }
            }
        }

        for (int k = 0; k < n; k++) {

            for (int i = 0; i < n; i++) {

                for (int j = 0; j < n; j++) {

                    if (distance[i][k] != INF &&
                            distance[k][j] != INF &&
                            distance[i][k] + distance[k][j]
                            < distance[i][j]) {

                        distance[i][j] =
                                distance[i][k] + distance[k][j];

                        next[i][j] = next[i][k];
                    }
                }
            }
        }
    }

    // Display all-pairs shortest distance table
    public void displayDistanceTable() {

        int n = graph.getLocationCount();

        System.out.println("\n======= SHORTEST DISTANCE TABLE =======");

        System.out.printf("%-20s", "Location");

        for (int i = 0; i < n; i++) {
            System.out.printf("%-15s",
                    graph.getLocation(i).getName());
        }

        System.out.println();

        for (int i = 0; i < n; i++) {

            System.out.printf("%-20s",
                    graph.getLocation(i).getName());

            for (int j = 0; j < n; j++) {

                if (distance[i][j] == INF) {
                    System.out.printf("%-15s", "INF");
                } else {
                    System.out.printf("%-15.2f", distance[i][j]);
                }
            }

            System.out.println();
        }

        System.out.println("=======================================");
    }

    // Display shortest route between two locations
    public void showShortestPath(String sourceName,
                                 String destinationName) {

        int source = graph.findLocation(sourceName);
        int destination = graph.findLocation(destinationName);

        if (source == -1 || destination == -1) {
            System.out.println("Invalid location name!");
            return;
        }

        if (next[source][destination] == -1) {
            System.out.println("No route available!");
            return;
        }

        System.out.println("\n======= SHORTEST ROUTE =======");

        int current = source;

        System.out.print(graph.getLocation(current).getName());

        while (current != destination) {

            current = next[current][destination];

            System.out.print(" -> "
                    + graph.getLocation(current).getName());
        }

        System.out.printf("%nTotal distance: %.2f km%n",
                distance[source][destination]);

        System.out.println("==============================");
    }

    // Recommend the location with the smallest maximum distance
    public void recommendFireStation() {

        int n = graph.getLocationCount();

        double bestMaximum = INF;
        int bestLocation = -1;

        for (int i = 0; i < n; i++) {

            double maximum = 0;
            boolean canReachAll = true;

            for (int j = 0; j < n; j++) {

                if (distance[i][j] == INF) {
                    canReachAll = false;
                    break;
                }

                maximum = Math.max(maximum, distance[i][j]);
            }

            if (canReachAll && maximum < bestMaximum) {
                bestMaximum = maximum;
                bestLocation = i;
            }
        }

        System.out.println("\n======= FIRE STATION PLANNER =======");

        if (bestLocation == -1) {
            System.out.println(
                "No single location can reach every area. "
                + "The city graph is disconnected."
            );
        } else {
            System.out.println("Recommended location: "
                    + graph.getLocation(bestLocation).getName());

            System.out.printf("Maximum distance to any location: %.2f km%n",
                    bestMaximum);
        }

        System.out.println("====================================");
    }
}
