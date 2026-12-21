
package smartcitynetwork;

import java.util.Scanner;

public class Main {

    private static Scanner input = new Scanner(System.in);

    private static Graph graph;
    private static HashTable directory;

    public static void main(String[] args) {

        directory = new HashTable();

        graph = CityDataLoader.loadCityData(
                "data/city.txt", directory);

        if (graph == null || graph.getLocationCount() == 0) {
            System.out.println("City data could not be loaded!");
            return;
        }

        int choice;

        do {

            System.out.println("\n");
            System.out.println("========================================");
            System.out.println("       SMART CITY NETWORK PLANNER");
            System.out.println("========================================");
            System.out.println("1. Location Directory");
            System.out.println("2. City Map");
            System.out.println("3. Network Check");
            System.out.println("4. Fibre Network Planner");
            System.out.println("5. Emergency Dispatch");
            System.out.println("6. Fire Station Planner");
            System.out.println("0. Exit");
            System.out.println("========================================");

            System.out.print("Enter your choice: ");
            choice = readInt();

            switch (choice) {

                case 1:
                    locationDirectory();
                    break;

                case 2:
                    cityMap();
                    break;

                case 3:
                    networkCheck();
                    break;

                case 4:
                    fibrePlanner();
                    break;

                case 5:
                    emergencyDispatch();
                    break;

                case 6:
                    fireStationPlanner();
                    break;

                case 0:
                    System.out.println(
                            "Thank you for using SmartCityNetwork!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    // INPUT METHODS

    private static int readInt() {

        while (!input.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            input.next();
        }

        return input.nextInt();
    }

    private static String readLocation() {

        System.out.print("Enter location name: ");
        return input.next();
    }

    // MODULE 1: LOCATION DIRECTORY

    private static void locationDirectory() {

        int choice;

        do {

            System.out.println("\n===== LOCATION DIRECTORY =====");
            System.out.println("1. Search location");
            System.out.println("2. Add location");
            System.out.println("3. Delete location");
            System.out.println("4. Display hash table");
            System.out.println("5. Display load factor");
            System.out.println("6. Display collisions");
            System.out.println("0. Back to main menu");

            System.out.print("Enter choice: ");
            choice = readInt();

            switch (choice) {

                case 1: {

                    String name = readLocation();

                    Location result = directory.search(name);

                    if (result != null) {

                        result.displayLocation();

                        int index = graph.findLocation(name);

                        System.out.println("Connected roads:");

                        for (Graph.Edge edge :
                                graph.getAdjacencyList().get(index)) {

                            System.out.println(
                                    graph.getLocation(
                                            edge.getDestination()
                                    ).getName()
                                    + " - "
                                    + edge.getDistance()
                                    + " km"
                            );
                        }

                    } else {
                        System.out.println("Location not found!");
                    }

                    break;
                }

                case 2: {

                    System.out.print("Enter new location name: ");
                    String name = input.next();

                    System.out.print(
                            "Enter type (H = Hospital, N = Normal): ");
                    String type = input.next();

                    boolean added =
                            graph.addNewLocation(name, type);

                    if (added) {

                        int index = graph.findLocation(name);

                        directory.insert(graph.getLocation(index));

                        System.out.println(
                                "Location added successfully!");

                    } else {
                        System.out.println(
                                "Location already exists or invalid type!");
                    }

                    break;
                }

                case 3: {

                    String name = readLocation();

                    if (directory.search(name) == null) {
                        System.out.println("Location not found!");
                        break;
                    }

                    boolean deleted = graph.deleteLocation(name);

                    if (deleted) {

                        directory.delete(name);

                        System.out.println(
                                "Location and connected roads deleted!");

                    } else {
                        System.out.println("Deletion failed!");
                    }

                    break;
                }

                case 4:
                    directory.displayHashTable();
                    break;

                case 5:
                    System.out.println("Load Factor: "
                            + directory.getLoadFactor());
                    break;

                case 6:
                    directory.displayHashTable();

                    System.out.println("Total collisions: "
                            + directory.getCollisions());
                    break;

                case 0:
                    System.out.println("Returning to main menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    // MODULE 2: CITY MAP

    private static void cityMap() {

        int choice;

        do {

            System.out.println("\n========== CITY MAP ==========");
            System.out.println("1. Display adjacency list");
            System.out.println("2. Display adjacency matrix");
            System.out.println("3. Add road");
            System.out.println("4. Remove road");
            System.out.println("5. Count locations and roads");
            System.out.println("6. Find busiest junction");
            System.out.println("0. Back");

            System.out.print("Enter choice: ");
            choice = readInt();

            switch (choice) {

                case 1:
                    graph.displayAdjacencyList();
                    break;

                case 2:
                    graph.displayAdjacencyMatrix();
                    break;

                case 3: {

                    String a = readLocation();
                    String b = readLocation();

                    System.out.print("Enter distance in km: ");

                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid distance!");
                        input.next();
                        break;
                    }

                    double distance = input.nextDouble();

                    int x = graph.findLocation(a);
                    int y = graph.findLocation(b);

                    if (x != -1 && y != -1
                            && graph.addRoad(x, y, distance)) {

                        System.out.println("Road added successfully!");

                    } else {
                        System.out.println(
                                "Invalid locations, distance, "
                                + "or road already exists!");
                    }

                    break;
                }

                case 4: {

                    String a = readLocation();
                    String b = readLocation();

                    int x = graph.findLocation(a);
                    int y = graph.findLocation(b);

                    if (x != -1 && y != -1
                            && graph.removeRoad(x, y)) {

                        System.out.println("Road removed!");

                    } else {
                        System.out.println("Road not found!");
                    }

                    break;
                }

                case 5:

                    System.out.println("Total locations: "
                            + graph.getLocationCount());

                    System.out.println("Total roads: "
                            + graph.getRoadCount());

                    break;

                case 6:

                    System.out.println("Busiest junction: "
                            + graph.getBusiestJunction());

                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    // MODULE 3: NETWORK CHECK

    private static void networkCheck() {

        Traversal traversal = new Traversal(graph);

        System.out.println("\n========== NETWORK CHECK ==========");
        System.out.println("1. Breadth First Search (BFS)");
        System.out.println("2. Depth First Search (DFS)");
        System.out.println("3. Check connectivity");
        System.out.println("4. Minimum number of roads");
        System.out.println("0. Back");

        System.out.print("Enter choice: ");
        int choice = readInt();

        switch (choice) {

            case 1:
                traversal.BFS(readLocation());
                break;

            case 2:
                traversal.DFS(readLocation());
                break;

            case 3:

                if (traversal.isConnected()) {
                    System.out.println("Network is connected!");
                } else {
                    System.out.println("Network is disconnected!");
                }

                break;

            case 4: {

                String source = readLocation();
                String destination = readLocation();

                traversal.minimumRoads(source, destination);

                break;
            }

            case 0:
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }

    // MODULE 4: FIBRE NETWORK PLANNER

    private static void fibrePlanner() {

        System.out.println("\n======= FIBRE NETWORK PLANNER =======");
        System.out.println("1. Kruskal Algorithm");
        System.out.println("2. Prim Algorithm");
        System.out.println("0. Back");

        System.out.print("Enter choice: ");
        int choice = readInt();

        switch (choice) {

            case 1:

                Kruskal kruskal = new Kruskal(graph);
                kruskal.findMST();

                break;

            case 2:

                Prim prim = new Prim(graph);
                prim.findMST(readLocation());

                break;

            case 0:
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }

    // MODULE 5: EMERGENCY DISPATCH

    private static void emergencyDispatch() {

        EmergencyDispatch dispatch =
                new EmergencyDispatch(graph);

        System.out.println("\n======= EMERGENCY DISPATCH =======");
        System.out.println("1. Find nearest hospital");
        System.out.println("2. Close road and find alternative route");
        System.out.println("0. Back");

        System.out.print("Enter choice: ");
        int choice = readInt();

        switch (choice) {

            case 1:

                dispatch.findNearestHospital(readLocation());

                break;

            case 2: {

                System.out.println("Enter first road location:");
                String a = readLocation();

                System.out.println("Enter second road location:");
                String b = readLocation();

                System.out.println("Enter emergency location:");
                String emergency = readLocation();

                dispatch.closeRoad(a, b, emergency);

                break;
            }

            case 0:
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }

    // MODULE 6: FIRE STATION PLANNER

    private static void fireStationPlanner() {

        FloydWarshall planner = new FloydWarshall(graph);

        System.out.println("\n======= FIRE STATION PLANNER =======");
        System.out.println("1. Display shortest distance table");
        System.out.println("2. Find shortest route");
        System.out.println("3. Recommend fire station location");
        System.out.println("0. Back");

        System.out.print("Enter choice: ");
        int choice = readInt();

        switch (choice) {

            case 1:

                planner.displayDistanceTable();

                break;

            case 2: {

                String source = readLocation();
                String destination = readLocation();

                planner.showShortestPath(source, destination);

                break;
            }

            case 3:

                planner.recommendFireStation();

                break;

            case 0:
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }
}
