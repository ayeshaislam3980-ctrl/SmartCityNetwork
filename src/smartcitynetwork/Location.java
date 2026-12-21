
package smartcitynetwork;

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

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public void displayLocation() {
        System.out.println("Location: " + name);
        System.out.println("Type: " + type);
        System.out.println("Index: " + index);
    }
}
