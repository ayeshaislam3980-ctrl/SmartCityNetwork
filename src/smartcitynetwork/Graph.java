
package smartcitynetwork;

import java.util.ArrayList;

public class Graph {

    // Store city locations
    private ArrayList<Location> locations;

    // Adjacency list
    private ArrayList<ArrayList<Edge>> adjacencyList;

    // Adjacency matrix
    private double[][] adjacencyMatrix;

    // Edge class
    public static class Edge {

        private int destination;
        private double distance;

        public Edge(int destination, double distance) {
            this.destination = destination;
            this.distance = distance;
        }

        public int getDestination() {
            return destination;
        }

        public double getDistance() {
            return distance;
        }
    }

    // Constructor
    public Graph() {

        locations = new ArrayList<>();
        adjacencyList = new ArrayList<>();
        adjacencyMatrix = new double[0][0];
    }

    // Add location
    public void addLocation(Location location) {

        if (findLocation(location.getName()) != -1) {
            return;
        }

        int newIndex = locations.size();

        location.setIndex(newIndex);

        locations.add(location);
        adjacencyList.add(new ArrayList<>());

        resizeMatrix();
    }

    // Add a new location using name and type
    public boolean addNewLocation(String name, String type) {

        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        if (!type.equalsIgnoreCase("H")
                && !type.equalsIgnoreCase("N")) {
            return false;
        }

        if (findLocation(name) != -1) {
            return false;
        }

        Location location =
                new Location(name, type.toUpperCase(),
                        locations.size());

        addLocation(location);

        return true;
    }

    // Resize adjacency matrix
    private void resizeMatrix() {

        int n = locations.size();

        double[][] newMatrix = new double[n][n];

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                newMatrix[i][j] =
                        Double.POSITIVE_INFINITY;
            }

            newMatrix[i][i] = 0;
        }

        for (int i = 0; i < adjacencyList.size(); i++) {

            for (Edge edge : adjacencyList.get(i)) {

                newMatrix[i][edge.getDestination()] =
                        edge.getDistance();
            }
        }

        adjacencyMatrix = newMatrix;
    }

    // Find location index
    public int findLocation(String name) {

        for (int i = 0; i < locations.size(); i++) {

            if (locations.get(i).getName()
                    .equalsIgnoreCase(name)) {
                return i;
            }
        }

        return -1;
    }

    // Get location by index
    public Location getLocation(int index) {
        return locations.get(index);
    }

    // Get all locations
    public ArrayList<Location> getLocations() {
        return locations;
    }

    // Get location count
    public int getLocationCount() {
        return locations.size();
    }

    // Get adjacency list
    public ArrayList<ArrayList<Edge>> getAdjacencyList() {
        return adjacencyList;
    }

    // Get adjacency matrix
    public double[][] getAdjacencyMatrix() {
        return adjacencyMatrix;
    }

    // Add undirected road
    public boolean addRoad(int source, int destination,
                           double distance) {

        if (source < 0 || destination < 0
                || source >= locations.size()
                || destination >= locations.size()
                || source == destination
                || distance <= 0
                || Double.isNaN(distance)
                || Double.isInfinite(distance)) {
            return false;
        }

        // Prevent duplicate roads
        if (findEdge(source, destination) != null) {
            return false;
        }

        adjacencyList.get(source).add(
                new Edge(destination, distance));

        adjacencyList.get(destination).add(
                new Edge(source, distance));

        adjacencyMatrix[source][destination] = distance;
        adjacencyMatrix[destination][source] = distance;

        return true;
    }

    // Find a road
    public Edge findEdge(int source, int destination) {

        if (source < 0 || destination < 0
                || source >= locations.size()
                || destination >= locations.size()) {
            return null;
        }

        for (Edge edge : adjacencyList.get(source)) {

            if (edge.getDestination() == destination) {
                return edge;
            }
        }

        return null;
    }

    // Remove undirected road
    public boolean removeRoad(int source, int destination) {

        if (source < 0 || destination < 0
                || source >= locations.size()
                || destination >= locations.size()) {
            return false;
        }

        Edge edge = findEdge(source, destination);

        if (edge == null) {
            return false;
        }

        adjacencyList.get(source).remove(edge);

        Edge reverseEdge =
                findEdge(destination, source);

        if (reverseEdge != null) {
            adjacencyList.get(destination).remove(reverseEdge);
        }

        adjacencyMatrix[source][destination] =
                Double.POSITIVE_INFINITY;

        adjacencyMatrix[destination][source] =
                Double.POSITIVE_INFINITY;

        return true;
    }

    // Delete location and all connected roads
    public boolean deleteLocation(String name) {

        int index = findLocation(name);

        if (index == -1) {
            return false;
        }

        // Remove location and its adjacency list
        locations.remove(index);
        adjacencyList.remove(index);

        // Update destination indexes
        for (int i = 0; i < adjacencyList.size(); i++) {

            ArrayList<Edge> updatedEdges = new ArrayList<>();

            for (Edge edge : adjacencyList.get(i)) {

                int destination = edge.getDestination();

                if (destination == index) {
                    continue;
                }

                if (destination > index) {
                    destination--;
                }

                updatedEdges.add(
                        new Edge(destination, edge.getDistance()));
            }

            adjacencyList.set(i, updatedEdges);
        }

        // Update location indexes
        for (int i = 0; i < locations.size(); i++) {
            locations.get(i).setIndex(i);
        }

        // Rebuild adjacency matrix
        resizeMatrix();

        return true;
    }

    // Display adjacency list
    public void displayAdjacencyList() {

        System.out.println("\n======= CITY ADJACENCY LIST =======");

        for (int i = 0; i < locations.size(); i++) {

            System.out.print(
                    locations.get(i).getName() + " -> ");

            for (Edge edge : adjacencyList.get(i)) {

                System.out.print(
                        locations.get(edge.getDestination()).getName()
                        + " (" + edge.getDistance() + " km), ");
            }

            System.out.println();
        }
    }

    // Display adjacency matrix
    public void displayAdjacencyMatrix() {

        System.out.println("\n======= CITY ADJACENCY MATRIX =======");

        System.out.printf("%-20s", "");

        for (Location location : locations) {
            System.out.printf("%-15s", location.getName());
        }

        System.out.println();

        for (int i = 0; i < locations.size(); i++) {

            System.out.printf("%-20s",
                    locations.get(i).getName());

            for (int j = 0; j < locations.size(); j++) {

                if (adjacencyMatrix[i][j] ==
                        Double.POSITIVE_INFINITY) {

                    System.out.printf("%-15s", "INF");

                } else {

                    System.out.printf("%-15.2f",
                            adjacencyMatrix[i][j]);
                }
            }

            System.out.println();
        }
    }

    // Count undirected roads
    public int getRoadCount() {

        int count = 0;

        for (ArrayList<Edge> edges : adjacencyList) {
            count += edges.size();
        }

        return count / 2;
    }

    // Get degree of a location
    public int getDegree(int index) {

        if (index < 0 || index >= locations.size()) {
            return 0;
        }

        return adjacencyList.get(index).size();
    }

    // Find busiest junction
    public String getBusiestJunction() {

        if (locations.isEmpty()) {
            return "No locations available";
        }

        int maximumDegree = -1;
        String busiest = "";

        for (int i = 0; i < locations.size(); i++) {

            int degree = getDegree(i);

            if (degree > maximumDegree) {

                maximumDegree = degree;
                busiest = locations.get(i).getName();
            }
        }

        return busiest + " ("
                + maximumDegree + " connected roads)";
    }
}
