
package smartcitynetwork;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class CityDataLoader {

    public static Graph loadCityData(
            String filename, HashTable directory) {

        Graph graph = new Graph();

        try (Scanner scanner = new Scanner(new File(filename))) {

            // Read number of locations and roads
            int numberOfLocations = scanner.nextInt();
            int numberOfRoads = scanner.nextInt();

            // Load locations
            for (int i = 0; i < numberOfLocations; i++) {

                String name = scanner.next();
                String type = scanner.next();

                Location location =
                        new Location(name, type, i);

                graph.addLocation(location);
                directory.insert(location);
            }

            // Load roads
            for (int i = 0; i < numberOfRoads; i++) {

                String from = scanner.next();
                String to = scanner.next();
                double distance = scanner.nextDouble();

                int source = graph.findLocation(from);
                int destination = graph.findLocation(to);

                if (source != -1 && destination != -1) {

                    graph.addRoad(source, destination, distance);

                } else {

                    System.out.println(
                        "Warning: Road skipped because a location "
                        + "was not found: " + from + " - " + to
                    );
                }
            }

            System.out.println("\nCity data loaded successfully!");
            System.out.println("Locations: "
                    + graph.getLocationCount());
            System.out.println("Roads: "
                    + graph.getRoadCount());

        } catch (FileNotFoundException e) {

            System.out.println("ERROR: city.txt file not found!");
            System.out.println("Check the data folder location.");

        } catch (Exception e) {

            System.out.println("ERROR while reading city data: "
                    + e.getMessage());
        }

        return graph;
    }
}

