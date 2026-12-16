
package smartcity;

import java.util.ArrayList;
import java.util.List;

public class CityGraph {

    private ArrayList<Location> locations;
    private ArrayList<Road> roads;
    private ArrayList<Road>[] adjacency;
    private double[][] matrix;
    private HashTable directory;

    @SuppressWarnings("unchecked")
    public CityGraph(int capacity) {

        locations = new ArrayList<>();
        roads = new ArrayList<>();

        adjacency = new ArrayList[capacity];

        for (int i = 0; i < capacity; i++) {
            adjacency[i] = new ArrayList<>();
        }

        matrix = new double[capacity][capacity];

        for (int i = 0; i < capacity; i++) {
            for (int j = 0; j < capacity; j++) {
                matrix[i][j] = (i == j) ? 0 :
                    Double.POSITIVE_INFINITY;
            }
        }

        directory = new HashTable(capacity * 2);
    }

    public int size() {
        return locations.size();
    }

    public int roadCount() {
        return roads.size();
    }

    public Location getLocation(int index) {
        return locations.get(index);
    }

    public List<Location> getLocations() {
        return locations;
    }

    public List<Road> getRoads() {
        return roads;
    }

    public ArrayList<Road> getNeighbors(int index) {
        return adjacency[index];
    }

    public double[][] getMatrix() {
        return matrix;
    }

    public HashTable getDirectory() {
        return directory;
    }

    public int findLocation(String name) {
        return directory.search(name);
    }

    // Add location
    public void addLocation(String name, String type) {

        if (findLocation(name) != -1) {
            System.out.println("Location already exists.");
            return;
        }

        if (size() >= adjacency.length) {
            System.out.println("Maximum capacity reached.");
            return;
        }

        if (!type.equalsIgnoreCase("H") &&
            !type.equalsIgnoreCase("N")) {
            System.out.println("Enter H or N.");
            return;
        }

        int index = size();

        locations.add(new Location(name, type.toUpperCase(), index));

        directory.insert(name, index);
    }

    // Add road
    public void addRoad(String from, String to, double distance) {

        int u = findLocation(from);
        int v = findLocation(to);

        if (u == -1 || v == -1) {
            System.out.println("Location not found.");
            return;
        }

        if (u == v || distance <= 0) {
            System.out.println("Invalid road.");
            return;
        }

        if (matrix[u][v] != Double.POSITIVE_INFINITY) {
            System.out.println("Road already exists.");
            return;
        }

        Road road = new Road(u, v, distance);

        roads.add(road);

        adjacency[u].add(road);
        adjacency[v].add(new Road(v, u, distance));

        matrix[u][v] = distance;
        matrix[v][u] = distance;
    }

    // Remove road
    public void removeRoad(String from, String to) {

        int u = findLocation(from);
        int v = findLocation(to);

        if (u == -1 || v == -1 ||
            matrix[u][v] == Double.POSITIVE_INFINITY) {

            System.out.println("Road not found.");
            return;
        }

        matrix[u][v] = Double.POSITIVE_INFINITY;
        matrix[v][u] = Double.POSITIVE_INFINITY;

        adjacency[u].removeIf(r -> r.getDestination() == v);
        adjacency[v].removeIf(r -> r.getDestination() == u);

        roads.removeIf(r ->
            (r.getSource() == u && r.getDestination() == v) ||
            (r.getSource() == v && r.getDestination() == u));
    }

    // Delete location
    public void deleteLocation(String name) {

        int index = findLocation(name);

        if (index == -1) {
            System.out.println("Location not found.");
            return;
        }

        ArrayList<Location> oldLocations =
            new ArrayList<>(locations);

        ArrayList<Road> oldRoads =
            new ArrayList<>(roads);

        locations.clear();
        roads.clear();

        for (int i = 0; i < oldLocations.size(); i++) {

            if (i != index) {

                Location old = oldLocations.get(i);

                locations.add(new Location(
                    old.getName(),
                    old.getType(),
                    locations.size()));
            }
        }

        for (int i = 0; i < adjacency.length; i++) {
            adjacency[i].clear();
        }

        for (int i = 0; i < adjacency.length; i++) {
            for (int j = 0; j < adjacency.length; j++) {
                matrix[i][j] = (i == j) ? 0 :
                    Double.POSITIVE_INFINITY;
            }
        }

        directory.clear();

        for (Location loc : locations) {
            directory.insert(loc.getName(), loc.getIndex());
        }

        for (Road r : oldRoads) {

            if (r.getSource() == index ||
                r.getDestination() == index) {
                continue;
            }

            int u = r.getSource() > index ?
                r.getSource() - 1 : r.getSource();

            int v = r.getDestination() > index ?
                r.getDestination() - 1 : r.getDestination();

            addRoad(
                locations.get(u).getName(),
                locations.get(v).getName(),
                r.getDistance());
        }
    }

    // Display adjacency list
    public void displayAdjacencyList() {

        System.out.println("\nADJACENCY LIST");

        for (int i = 0; i < size(); i++) {

            System.out.print(
                locations.get(i).getName() + " -> ");

            for (Road r : adjacency[i]) {

                System.out.print(
                    locations.get(r.getDestination()).getName()
                    + "(" + r.getDistance() + " km) ");
            }

            System.out.println();
        }
    }

    // Display adjacency matrix
    public void displayAdjacencyMatrix() {

        System.out.println("\nADJACENCY MATRIX");

        System.out.printf("%18s", "");

        for (Location loc : locations) {
            System.out.printf("%18s", loc.getName());
        }

        System.out.println();

        for (int i = 0; i < size(); i++) {

            System.out.printf(
                "%18s", locations.get(i).getName());

            for (int j = 0; j < size(); j++) {

                if (matrix[i][j] ==
                    Double.POSITIVE_INFINITY) {

                    System.out.printf("%18s", "INF");

                } else {

                    System.out.printf("%18.1f", matrix[i][j]);
                }
            }

            System.out.println();
        }
    }

    // Display location details
    public void displayLocationDetails(String name) {

        int index = findLocation(name);

        if (index == -1) {
            System.out.println("Location not found.");
            return;
        }

        locations.get(index).display();

        System.out.println("Connected roads:");

        for (Road r : adjacency[index]) {

            System.out.println(
                locations.get(r.getDestination()).getName()
                + " - " + r.getDistance() + " km");
        }
    }

    // City statistics
    public void displayStats() {

        System.out.println("Locations: " + size());
        System.out.println("Roads: " + roadCount());

        int busiest = -1;
        int max = -1;

        for (int i = 0; i < size(); i++) {

            if (adjacency[i].size() > max) {
                max = adjacency[i].size();
                busiest = i;
            }
        }

        if (busiest >= 0) {

            System.out.println(
                "Busiest junction: " +
                locations.get(busiest).getName());
        }
    }
}
