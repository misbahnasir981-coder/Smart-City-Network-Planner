
package smartcity;

import java.util.Scanner;

public class Main {

    private static Scanner input = new Scanner(System.in);
    private static CityGraph graph;

    public static void main(String[] args) {

        try {
            graph = CityFileManager.load("data/city.txt");
            System.out.println("City data loaded successfully!");
        } 
        catch (Exception e) {
            System.out.println("Error loading city.txt file.");
            System.out.println(e.getMessage());
            return;
        }

        int choice;

        do {
            System.out.println("\n===== SMART CITY NETWORK PLANNER =====");
            System.out.println("1. Location Directory");
            System.out.println("2. City Map");
            System.out.println("3. BFS and DFS");
            System.out.println("4. Minimum Spanning Tree");
            System.out.println("5. Emergency Dispatch");
            System.out.println("6. Fire Station Planner");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    hashingMenu();
                    break;

                case 2:
                    graphMenu();
                    break;

                case 3:
                    networkMenu();
                    break;

                case 4:
                    System.out.println("\nKruskal Algorithm:");
                    GraphAlgorithms.kruskal(graph);

                    System.out.println("\nPrim Algorithm:");
                    GraphAlgorithms.prim(graph, 0);
                    break;

                case 5:
                    System.out.println("\nEmergency Dispatch:");
                    GraphAlgorithms.emergencyDispatch(graph, 0);
                    break;

                case 6:
                    System.out.println("\nFire Station Planner:");
                    GraphAlgorithms.floydWarshall(graph, input);
                    break;

                case 0:
                    System.out.println("Program ended.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    private static void hashingMenu() {

        int choice;

        do {
            System.out.println("\n--- LOCATION DIRECTORY ---");
            System.out.println("1. Display Locations");
            System.out.println("2. Search Location");
            System.out.println("3. Add Location");
            System.out.println("4. Delete Location");
            System.out.println("0. Back");

            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    graph.getDirectory().display();
                    break;

                case 2:
                    System.out.print("Enter location name: ");
                    String name = input.nextLine();
                    graph.displayLocationDetails(name);
                    break;

                case 3:
                    System.out.print("Enter location name: ");
                    String newName = input.nextLine();

                    System.out.print("Enter type (H/N): ");
                    String type = input.nextLine();

                    graph.addLocation(newName, type);
                    System.out.println("Location added.");
                    break;

                case 4:
                    System.out.print("Enter location name: ");
                    String deleteName = input.nextLine();

                    graph.deleteLocation(deleteName);
                    System.out.println("Location deleted.");
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    private static void graphMenu() {

        int choice;

        do {
            System.out.println("\n--- CITY MAP ---");
            System.out.println("1. Display Adjacency List");
            System.out.println("2. Display Adjacency Matrix");
            System.out.println("3. Add Road");
            System.out.println("4. Remove Road");
            System.out.println("5. Graph Statistics");
            System.out.println("0. Back");

            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    graph.displayAdjacencyList();
                    break;

                case 2:
                    graph.displayAdjacencyMatrix();
                    break;

                case 3:
                    System.out.print("Enter starting location: ");
                    String from = input.nextLine();

                    System.out.print("Enter ending location: ");
                    String to = input.nextLine();

                    System.out.print("Enter distance: ");
                    double distance = input.nextDouble();
                    input.nextLine();

                    graph.addRoad(from, to, distance);
                    System.out.println("Road added.");
                    break;

                case 4:
                    System.out.print("Enter starting location: ");
                    String start = input.nextLine();

                    System.out.print("Enter ending location: ");
                    String end = input.nextLine();

                    graph.removeRoad(start, end);
                    System.out.println("Road removed.");
                    break;

                case 5:
                    graph.displayStats();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    private static void networkMenu() {

        int choice;

        do {
            System.out.println("\n--- NETWORK CHECK ---");
            System.out.println("1. BFS");
            System.out.println("2. DFS");
            System.out.println("3. Connectivity");
            System.out.println("4. Fewest Roads Path");
            System.out.println("0. Back");

            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    GraphAlgorithms.bfs(graph);
                    break;

                case 2:
                    GraphAlgorithms.dfs(graph);
                    break;

                case 3:
                    GraphAlgorithms.connectivity(graph);
                    break;

                case 4:
                    GraphAlgorithms.fewestRoads(graph);
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }
}