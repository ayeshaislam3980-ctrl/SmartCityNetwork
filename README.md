# SmartCityNetwork

A Java console-based Data Structures lab project that models a fictional city's locations and two-way roads as a weighted, undirected graph. It provides location lookup, road/network analysis, fibre-network planning, emergency routing, and fire-station location recommendations.

## Project contents

```text
SmartCityNetwork/
├── src/
│   ├── module-info.java
│   └── smartcitynetwork/
│       ├── Main.java
│       ├── Location.java
│       ├── HashTable.java
│       ├── Graph.java
│       ├── CityDataLoader.java
│       ├── Traversal.java
│       ├── Dijkstra.java
│       ├── EmergencyDispatch.java
│       ├── Kruskal.java
│       ├── MinHeap.java
│       ├── Prim.java
│       └── FloydWarshall.java
├── data/
│   └── city.txt
├── city_graph.png
└── README.md
```

## Features and modules

1. **Location Directory (Hash Table):** Uses a custom string hash function and separate chaining to insert, search, delete, and display locations. It reports the load factor and collisions.
2. **City Map (Weighted Graph):** Stores two-way roads using an adjacency list and adjacency matrix. Supports adding/removing roads, counting locations/roads, and finding the busiest junction.
3. **Network Check:** Runs Breadth-First Search (BFS), Depth-First Search (DFS), checks whether the graph is connected, and finds the minimum number of roads between two locations using BFS.
4. **Fibre Network Planner:** Runs Kruskal's minimum spanning tree algorithm using a Disjoint Set / Union-Find structure, and Prim's algorithm using a custom binary min-heap.
5. **Emergency Dispatch:** Uses Dijkstra's shortest-path algorithm to find the nearest reachable hospital and display its route. It can close a selected road and recalculate the route.
6. **Fire Station Planner:** Uses Floyd-Warshall to display all-pairs shortest distances, reconstruct a shortest route, and recommend the location with the smallest maximum distance to all other locations (when all locations are mutually reachable).

## Data structures and algorithms

- Weighted, undirected graph
- Adjacency list and adjacency matrix
- Hash table with separate chaining and a custom hash function
- Queue for BFS; recursion for DFS
- Disjoint Set / Union-Find with path compression and union by rank
- Custom binary min-heap for Prim's algorithm
- Stack for shortest-route reconstruction
- Dijkstra's shortest-path algorithm
- Floyd-Warshall all-pairs shortest-path algorithm
- Kruskal's and Prim's minimum spanning tree algorithms

## City dataset

`data/city.txt` contains **15 locations** and **25 undirected roads**. Each location is marked `H` (hospital) or `N` (normal location). Road distances are measured in kilometres.

The first line contains the number of locations and roads. It is followed by one `name type` line per location, then one `from to distance` line per road.

### City graph

![SmartCityNetwork weighted city graph](city_graph.png)

## How to run in Eclipse

1. Install a Java Development Kit (JDK 21 is the configured project level; a compatible JDK can be used if the project settings are adjusted).
2. Open Eclipse and choose **File → Import → Existing Projects into Workspace**.
3. Select the extracted `SmartCityNetwork` project folder and finish the import.
4. Make sure the working directory is the project root so that `data/city.txt` can be found. In Eclipse, open **Run → Run Configurations → Java Application → Main → Arguments → Working Directory**, choose **Other**, and select the `SmartCityNetwork` project directory if needed.
5. Open `src/smartcitynetwork/Main.java`, then choose **Run As → Java Application**.
6. Use the numbered console menus to open each module. Location names in the sample data use underscores, for example `Central_Hospital` and `North_Sector`.

## Algorithm time complexity

Let **V** be the number of locations (vertices) and **E** the number of roads (edges).

| Operation / algorithm | Time complexity | Notes |
|---|---:|---|
| Hash-table search/insert/delete | Average O(1 + α); worst O(V) | α is the load factor; separate chaining is used. |
| Graph location lookup | O(V) | The current implementation scans the location list by name. |
| Add/remove road | O(degree(u)) | The adjacency-list implementation searches the selected vertex's list; matrix update is O(1). |
| Display adjacency list | O(V + E) | Each undirected road appears twice in the adjacency list. |
| Display adjacency matrix | O(V²) | Visits every matrix cell. |
| BFS / DFS / connectivity check | O(V + E) | Adjacency-list traversal. |
| Minimum number of roads (BFS) | O(V + E) | Unweighted shortest path in number of edges. |
| Kruskal | O(E log E) | Sorting edges dominates; Union-Find operations are near-constant amortized. |
| Prim with binary min-heap | O((V + E) log E) | Heap may contain duplicate candidate entries. |
| Dijkstra in Emergency Dispatch | O(V² + E) | Array-based minimum selection, using adjacency lists for relaxation. |
| Floyd-Warshall | O(V³) | Three nested loops over vertices. |
| Floyd-Warshall storage | O(V²) | Distance and next-hop matrices. |

## Module output

The following images are rendered from console output produced by the Java program.

![Location directory](screenshots/module-1.png)
![City map](screenshots/module-2.png)
![Network check](screenshots/module-3.png)
![Fibre planner](screenshots/module-4.png)
![Emergency dispatch](screenshots/module-5.png)
![Fire station planner](screenshots/module-6.png)

## Notes

The original Java source is preserved. The program compiles with Java 17.
The original connectivity check reports connected or disconnected without
listing each separate area. The file loader resolves road endpoints through
the graph's name search. These two details still need work to meet every
assignment requirement.
