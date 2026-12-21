
package smartcitynetwork;

public class Prim {

    private Graph graph;

    public Prim(Graph graph) {
        this.graph = graph;
    }

    public void findMST(String startName) {

        int n = graph.getLocationCount();
        int start = graph.findLocation(startName);

        if (start == -1) {
            System.out.println("Location not found!");
            return;
        }

        boolean[] visited = new boolean[n];
        double[] key = new double[n];
        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            key[i] = Double.MAX_VALUE;
            parent[i] = -1;
        }

        MinHeap minHeap = new MinHeap();

        key[start] = 0;
        minHeap.insert(start, 0);

        double totalCost = 0;
        int selected = 0;

        System.out.println("\n========== PRIM MST ==========");

        while (!minHeap.isEmpty()) {

            MinHeap.HeapNode current = minHeap.extractMin();

            int u = current.vertex;

            // Ignore outdated heap entries
            if (visited[u]) {
                continue;
            }

            visited[u] = true;

            if (parent[u] != -1) {

                String from =
                    graph.getLocation(parent[u]).getName();

                String to =
                    graph.getLocation(u).getName();

                System.out.println(from + " -- " + to
                        + " = " + key[u] + " km");

                totalCost += key[u];
                selected++;
            }

            for (Graph.Edge edge :
                    graph.getAdjacencyList().get(u)) {

                int v = edge.getDestination();
                double distance = edge.getDistance();

                if (!visited[v] && distance < key[v]) {

                    key[v] = distance;
                    parent[v] = u;

                    minHeap.insert(v, distance);
                }
            }
        }

        System.out.println("-------------------------------");
        System.out.println("Selected roads: " + selected);
        System.out.printf("Total cable length: %.2f km%n", totalCost);

        if (selected != n - 1) {
            System.out.println(
                "WARNING: City is disconnected. "
                + "A complete MST is not possible."
            );
        }

        System.out.println("===============================");
    }
}
