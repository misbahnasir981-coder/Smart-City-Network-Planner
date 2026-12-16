
package smartcity;

public class Location {

    private String name;
    private String type;
    private int index;

    public Location(String name, String type, int index) {
        this.name = name;
        this.type = type;
        this.index = index;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getIndex() {
        return index;
    }

    public void display() {
        System.out.println("Location: " + name);
        System.out.println("Type: " + type);
        System.out.println("Index: " + index);
    }
}
