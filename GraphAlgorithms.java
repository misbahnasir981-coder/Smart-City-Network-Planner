package smartcity;

import java.util.*;

public class GraphAlgorithms {

    // BFS
    public static void bfs(CityGraph g, int start) {

        boolean[] visited = new boolean[g.size()];
        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        System.out.print("BFS: ");

        while (!queue.isEmpty()) {

            int u = queue.remove();

            System.out.print(g.getLocation(u).getName() + " ");

            for (Road r : g.getNeighbors(u)) {

                int v = r.getDestination();

                if (!visited[v]) {
                    visited[v] = true;
                    queue.add(v);
                }
            }
        }

        System.out.println();
    }

    // DFS
    public static void dfs(CityGraph g, int start) {

        boolean[] visited = new boolean[g.size()];

        System.out.print("DFS: ");

        dfsHelper(g, start, visited);

        System.out.println();
    }

    private static void dfsHelper(
            CityGraph g, int current, boolean[] visited) {

        visited[current] = true;

        System.out.print(
            g.getLocation(current).getName() + " ");

        for (Road r : g.getNeighbors(current)) {

            int next = r.getDestination();

            if (!visited[next]) {
                dfsHelper(g, next, visited);
            }
        }
    }

    // Connectivity check
    public static void connectivity(CityGraph g) {

        boolean[] visited = new boolean[g.size()];
        int areas = 0;

        for (int i = 0; i < g.size(); i++) {

            if (!visited[i]) {

                areas++;

                System.out.print("Area " + areas + ": ");

                Queue<Integer> queue = new LinkedList<>();

                queue.add(i);
                visited[i] = true;

                while (!queue.isEmpty()) {

                    int u = queue.remove();

                    System.out.print(
                        g.getLocation(u).getName() + " ");

                    for (Road r : g.getNeighbors(u)) {

                        int v = r.getDestination();

                        if (!visited[v]) {
                            visited[v] = true;
                            queue.add(v);
                        }
                    }
                }

                System.out.println();
            }
        }

        if (areas == 1) {
            System.out.println("City is connected.");
        } else {
            System.out.println("City is not connected.");
        }
    }

    // Fewest roads using BFS
    public static void fewestRoads(
            CityGraph g, int start, int end) {

        boolean[] visited = new boolean[g.size()];
        int[] parent = new int[g.size()];

        Arrays.fill(parent, -1);

        Queue<Integer> queue = new LinkedList<>();

        queue.add(start);
        visited[start] = true;

        while (!queue.isEmpty()) {

            int u = queue.remove();

            for (Road r : g.getNeighbors(u)) {

                int v = r.getDestination();

                if (!visited[v]) {

                    visited[v] = true;
                    parent[v] = u;

                    queue.add(v);
                }
            }
        }

        if (!visited[end]) {
            System.out.println("No route exists.");
            return;
        }

        ArrayList<Integer> path = new ArrayList<>();

        for (int i = end; i != -1; i = parent[i]) {
            path.add(i);
        }

        Collections.reverse(path);

        System.out.println("Fewest roads: " + (path.size() - 1));

        for (int i : path) {
            System.out.print(g.getLocation(i).getName() + " ");
        }

        System.out.println();
    }

    // Disjoint Set Union for Kruskal
    static class DSU {

        int[] parent;
        int[] rank;

        DSU(int n) {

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
            }

            else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            }

            else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }

            return true;
        }
    }

    // Kruskal Algorithm
    public static void kruskal(CityGraph g) {

        ArrayList<Road> sorted =
            new ArrayList<>(g.getRoads());

        sorted.sort(
            Comparator.comparingDouble(Road::getDistance));

        DSU dsu = new DSU(g.size());

        double total = 0;
        int accepted = 0;

        System.out.println("\nKRUSKAL ALGORITHM");

        for (Road r : sorted) {

            String a =
                g.getLocation(r.getSource()).getName();

            String b =
                g.getLocation(r.getDestination()).getName();

            if (dsu.union(
                r.getSource(), r.getDestination())) {

                System.out.println("Accepted: " + a + " - " + b);

                total += r.getDistance();
                accepted++;
            }

            else {
                System.out.println(
                    "Rejected: " + a + " - " + b
                    + " (Cycle)");
            }
        }

        System.out.println("Total cable length: " + total);

        if (accepted != g.size() - 1) {
            System.out.println("Graph is disconnected; complete MST not possible.");
        }
    }

    // Custom Min Heap for Prim
    static class MinHeap {

        ArrayList<Road> heap = new ArrayList<>();

        void add(Road road) {

            heap.add(road);

            int i = heap.size() - 1;

            while (i > 0) {

                int parent = (i - 1) / 2;

                if (heap.get(parent).getDistance()
                    <= heap.get(i).getDistance()) {
                    break;
                }

                Collections.swap(heap, parent, i);

                i = parent;
            }
        }

        Road removeMin() {

            Road result = heap.get(0);

            Road last = heap.remove(heap.size() - 1);

            if (!heap.isEmpty()) {

                heap.set(0, last);

                int i = 0;

                while (true) {

                    int left = 2 * i + 1;
                    int right = 2 * i + 2;
                    int smallest = i;

                    if (left < heap.size() &&
                        heap.get(left).getDistance()
                        < heap.get(smallest).getDistance()) {

                        smallest = left;
                    }

                    if (right < heap.size() &&
                        heap.get(right).getDistance()
                        < heap.get(smallest).getDistance()) {

                        smallest = right;
                    }

                    if (smallest == i) {
                        break;
                    }

                    Collections.swap(heap, i, smallest);

                    i = smallest;
                }
            }

            return result;
        }

        boolean isEmpty() {
            return heap.isEmpty();
        }
    }

    // Prim Algorithm
    public static void prim(CityGraph g, int start) {

        boolean[] visited = new boolean[g.size()];

        MinHeap heap = new MinHeap();

        visited[start] = true;

        for (Road r : g.getNeighbors(start)) {
            heap.add(r);
        }

        double total = 0;
        int accepted = 0;

        System.out.println("\nPRIM ALGORITHM");

        while (!heap.isEmpty() &&
               accepted < g.size() - 1) {

            Road r = heap.removeMin();

            int u = r.getSource();
            int v = r.getDestination();

            if (visited[v]) {
                continue;
            }

            visited[v] = true;

            accepted++;

            total += r.getDistance();

            System.out.println(
                g.getLocation(u).getName() + " - " +
                g.getLocation(v).getName());

            for (Road next : g.getNeighbors(v)) {

                if (!visited[next.getDestination()]) {
                    heap.add(next);
                }
            }
        }

        System.out.println("Total cable length: " + total);

        if (accepted != g.size() - 1) {
            System.out.println("Graph is disconnected; complete MST not possible.");
        }
    }

    // Dijkstra helper
    private static double[] dijkstra(
            CityGraph g, int start,
            int[] parent) {

        int n = g.size();

        double[] distance = new double[n];

        boolean[] visited = new boolean[n];

        Arrays.fill(distance, Double.POSITIVE_INFINITY);
        Arrays.fill(parent, -1);

        distance[start] = 0;

        for (int count = 0; count < n; count++) {

            int u = -1;

            for (int i = 0; i < n; i++) {

                if (!visited[i] &&
                    (u == -1 || distance[i] < distance[u])) {

                    u = i;
                }
            }

            if (u == -1 ||
                distance[u] == Double.POSITIVE_INFINITY) {
                break;
            }

            visited[u] = true;

            for (Road r : g.getNeighbors(u)) {

                int v = r.getDestination();

                if (!visited[v] &&
                    distance[u] + r.getDistance()
                    < distance[v]) {

                    distance[v] =
                        distance[u] + r.getDistance();

                    parent[v] = u;
                }
            }
        }

        return distance;
    }

    // Emergency Dispatch
    public static double emergencyDispatch(
            CityGraph g, int emergency) {

        double bestDistance = Double.POSITIVE_INFINITY;

        int bestHospital = -1;
        int[] bestParent = null;

        for (int i = 0; i < g.size(); i++) {

            if (g.getLocation(i).getType().equals("H")) {

                int[] parent = new int[g.size()];

                double[] distance = dijkstra(g, i, parent);

                if (distance[emergency] < bestDistance) {

                    bestDistance = distance[emergency];

                    bestHospital = i;

                    bestParent = parent;
                }
            }
        }

        if (bestHospital == -1 ||
            bestDistance == Double.POSITIVE_INFINITY) {

            System.out.println("No hospital can reach this location.");

            return -1;
        }

        ArrayList<Integer> path = new ArrayList<>();

        for (int i = emergency; i != -1;
             i = bestParent[i]) {

            path.add(i);
        }

        Collections.reverse(path);

        System.out.println("Nearest Hospital: " +
            g.getLocation(bestHospital).getName());

        System.out.print("Route: ");

        for (int i = 0; i < path.size(); i++) {

            System.out.print(g.getLocation(path.get(i)).getName());

            if (i < path.size() - 1) {
                System.out.print(" -> ");
            }
        }

        System.out.printf("%nDistance: %.2f km%n", bestDistance);

        return bestDistance;
    }

    // Floyd-Warshall
    public static void floydWarshall(
            CityGraph g, Scanner sc) {

        int n = g.size();

        double[][] dist = new double[n][n];

        int[][] next = new int[n][n];

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                dist[i][j] = g.getMatrix()[i][j];

                next[i][j] =
                    (dist[i][j] == Double.POSITIVE_INFINITY)
                    ? -1 : j;
            }
        }

        for (int k = 0; k < n; k++) {

            for (int i = 0; i < n; i++) {

                for (int j = 0; j < n; j++) {

                    if (dist[i][k] != Double.POSITIVE_INFINITY &&
                        dist[k][j] != Double.POSITIVE_INFINITY &&
                        dist[i][k] + dist[k][j] < dist[i][j]) {

                        dist[i][j] =
                            dist[i][k] + dist[k][j];

                        next[i][j] = next[i][k];
                    }
                }
            }
        }

        // Display shortest distance table
        System.out.println("\nSHORTEST DISTANCE TABLE");

        System.out.printf("%18s", "");

        for (int i = 0; i < n; i++) {
            System.out.printf("%15s",
                g.getLocation(i).getName());
        }

        System.out.println();

        for (int i = 0; i < n; i++) {

            System.out.printf("%18s",
                g.getLocation(i).getName());

            for (int j = 0; j < n; j++) {

                if (dist[i][j] == Double.POSITIVE_INFINITY) {
                    System.out.printf("%15s", "INF");
                }

                else {
                    System.out.printf("%15.1f", dist[i][j]);
                }
            }

            System.out.println();
        }

        // Find best fire station location
        double bestDistance = Double.POSITIVE_INFINITY;

        int bestLocation = -1;

        for (int i = 0; i < n; i++) {

            double farthest = 0;

            for (int j = 0; j < n; j++) {
                farthest = Math.max(farthest, dist[i][j]);
            }

            if (farthest < bestDistance) {
                bestDistance = farthest;
                bestLocation = i;
            }
        }

        if (bestLocation != -1 &&
            bestDistance != Double.POSITIVE_INFINITY) {

            System.out.println("\nRecommended Fire Station: " +
                g.getLocation(bestLocation).getName());

            System.out.println("Farthest distance: " +
                bestDistance + " km");
        }

        else {
            System.out.println(
                "No single location can reach every location.");
        }

        // User-selected shortest path
        System.out.print("Enter starting location: ");

        String from = sc.nextLine().trim();

        System.out.print("Enter destination: ");

        String to = sc.nextLine().trim();

        int start = g.findLocation(from);

        int end = g.findLocation(to);

        if (start == -1 || end == -1) {

            System.out.println("Invalid location.");

        }

        else if (next[start][end] == -1) {

            System.out.println("No route exists.");

        }

        else {

            System.out.print("Shortest path: ");

            int current = start;

            System.out.print(g.getLocation(current).getName());

            while (current != end) {

                current = next[current][end];

                System.out.print(" -> " +
                    g.getLocation(current).getName());
            }

            System.out.println();

            System.out.println("Distance: " +
                dist[start][end] + " km");
        }
    }
}
