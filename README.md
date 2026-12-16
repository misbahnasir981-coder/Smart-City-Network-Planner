## Smart City Network Planner

## 1. Project Description

Smart City Network Planner is a Java-based console application developed for managing and analyzing a city's road network.

It uses Data Structures and Algorithms to manage city locations, find shortest routes, check network connectivity, and plan the lowest-cost internet cable network.

## 2. Technologies Used

- Java
- Eclipse IDE
- Graphs
- Hashing
- BFS and DFS
- Kruskal's Algorithm
- Prim's Algorithm
- Dijkstra's Algorithm
- Floyd-Warshall Algorithm

## 3. Project Features

### Module 1: Location Directory (Hashing)
- Add new locations.
- Search locations by name.
- Delete locations.
- Display the hash table.
- Handle collisions using hashing.

### Module 2: City Map (Graph)
- Display adjacency list.
- Display adjacency matrix.
- Add new roads.
- Remove existing roads.
- Display graph statistics.

### Module 3: Network Check (BFS and DFS)
- Perform Breadth First Search (BFS).
- Perform Depth First Search (DFS).
- Check network connectivity.
- Find the path with the fewest roads.

### Module 4: Fibre Network Planner (MST)
- Implement Kruskal's Algorithm.
- Implement Prim's Algorithm.
- Use Disjoint Set (Union-Find).
- Use Min-Heap.
- Calculate minimum cable length.

### Module 5: Emergency Dispatch (Dijkstra)
- Find the nearest hospital.
- Calculate the shortest emergency route.
- Display route distance.
- Check alternative routes after road closure.

### Module 6: Fire Station Planner (Floyd-Warshall)
- Calculate shortest distances between all locations.
- Display the shortest distance table.
- Find shortest paths.
- Recommend a suitable fire station location.

## 4. City Graph

The project uses a city network containing 15 locations and 25 roads.

Add your city graph picture here:

`![City Graph](images/city-graph.png)`

## 5. Project Structure

```text
SmartCityNetworkPlanner/
│
├── src/
│   └── smartcity/
│       ├── Main.java
│       ├── Location.java
│       ├── Road.java
│       ├── HashTable.java
│       ├── CityGraph.java
│       ├── CityFileManager.java
│       └── GraphAlgorithms.java
│
├── data/
│   └── city.txt
│
├── images/
│   └── city-graph.png
│
├── screenshots/
│
└── README.md
```

## 6. How to Run the Project

1. Open Eclipse IDE.
2. Import the SmartCityNetworkPlanner project.
3. Make sure the `data` folder contains `city.txt`.
4. Open `Main.java`.
5. Right-click and select Run As → Java Application.
6. Select a module from the main menu.

## 7. Time Complexity

| Algorithm / Operation | Time Complexity |
|---|---|
| Hash Table Search (Average) | O(1) |
| Hash Table Search (Worst) | O(V) |
| BFS | O(V + E) |
| DFS | O(V + E) |
| Connectivity Check | O(V + E) |
| Fewest Roads (BFS) | O(V + E) |
| Kruskal's Algorithm | O(E log E) |
| Prim's Algorithm (Min-Heap) | O((V + E) log V) |
| Dijkstra's Algorithm (Min-Heap) | O((V + E) log V) |
| Floyd-Warshall Algorithm | O(V³) |

## 8. Screenshots

Add screenshots of the output of all six modules:

1. Location Directory
2. City Map
3. BFS and DFS
4. Fibre Network Planner
5. Emergency Dispatch
6. Fire Station Planner

## 9. Conclusion

The Smart City Network Planner demonstrates the practical use of hashing, graphs, and graph algorithms. It helps manage city locations, analyze road connectivity, find shortest routes, and plan an efficient road network.

## 10. Repository

GitHub Repository: Add your GitHub repository link here.
