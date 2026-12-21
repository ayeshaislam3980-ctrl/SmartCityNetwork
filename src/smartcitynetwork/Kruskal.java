
package smartcitynetwork;

import java.util.*;

public class Kruskal {

    private Graph graph;

    public Kruskal(Graph graph) {
        this.graph = graph;
    }

    // Edge class
    static class MSTEdge {
        int source;
        int destination;
        double weight;

        MSTEdge(int source, int destination, double weight) {
            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }
    }

    // Disjoint Set / Union-Find
    static class DisjointSet {

        int[] parent;
        int[] rank;

        DisjointSet(int n) {
            parent = new int[n];
            rank = new int[n];

            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }

            return parent[x];
        }

        boolean union(int a, int b) {

            int rootA = find(a);
            int rootB = find(b);

            if (rootA == rootB) {
                return false;
            }

            if (rank[rootA] < rank[rootB]) {
                parent[rootA] = rootB;
            } else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            } else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }

            return true;
        }
    }

    // Kruskal algorithm
    public void findMST() {

        int n = graph.getLocationCount();

        ArrayList<MSTEdge> edges = new ArrayList<>();

        // Collect every undirected road once
        for (int i = 0; i < n; i++) {

            for (Graph.Edge edge :
                    graph.getAdjacencyList().get(i)) {

                int j = edge.getDestination();

                if (i < j) {
                    edges.add(new MSTEdge(
                            i, j, edge.getDistance()
                    ));
                }
            }
        }

        // Sort edges by weight
        edges.sort(Comparator.comparingDouble(e -> e.weight));

        DisjointSet ds = new DisjointSet(n);

        double totalCost = 0;
        int selected = 0;

        System.out.println("\n========== KRUSKAL MST ==========");

        for (MSTEdge edge : edges) {

            String source = graph.getLocation(edge.source).getName();
            String destination =
                    graph.getLocation(edge.destination).getName();

            if (ds.union(edge.source, edge.destination)) {

                System.out.println("ACCEPTED: "
                        + source + " -- " + destination
                        + " = " + edge.weight + " km");

                totalCost += edge.weight;
                selected++;

            } else {

                System.out.println("REJECTED: "
                        + source + " -- " + destination
                        + " (creates a cycle)");
            }
        }

        System.out.println("----------------------------------");
        System.out.println("Selected roads: " + selected);
        System.out.printf("Total cable length: %.2f km%n", totalCost);

        if (selected != n - 1) {
            System.out.println(
                    "WARNING: City is disconnected. "
                    + "A complete MST is not possible."
            );
        }

        System.out.println("==================================");
    }
}
