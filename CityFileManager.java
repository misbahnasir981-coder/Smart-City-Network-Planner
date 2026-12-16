
package smartcity;

import java.io.File;
import java.util.Scanner;

public class CityFileManager {

    public static CityGraph load(String fileName) throws Exception {

        File file = new File(fileName);

        System.out.println("Looking for file: " + file.getAbsolutePath());

        if (!file.exists()) {
            throw new Exception("city.txt file not found!");
        }

        Scanner input = new Scanner(file);

        int numberOfLocations = input.nextInt();
        int numberOfRoads = input.nextInt();

        CityGraph graph = new CityGraph(100);

        for (int i = 0; i < numberOfLocations; i++) {

            String name = input.next();
            String type = input.next();

            graph.addLocation(name, type);
        }

        for (int i = 0; i < numberOfRoads; i++) {

            String from = input.next();
            String to = input.next();
            double distance = input.nextDouble();

            graph.addRoad(from, to, distance);
        }

        input.close();

        return graph;
    }
}
