
public class Hospital {
    // =======================
    // ATTRIBUTES (Fields)
    // =======================
    private String name;                // Hospital name
    private String location;            // Hospital location
    private String yearsSinceInspection; // Combo box selection (e.g., "3 Years")

    // =======================
    // CONSTRUCTOR
    // =======================
    public Hospital(String name, String location, String yearsSinceInspection) {
        this.name = name;
        this.location = location;
        this.yearsSinceInspection = yearsSinceInspection;
    }

    // =======================
    // toString METHOD
    // =======================
    // Used to display hospital details in a single line of text
    @Override
    public String toString() {
        return "Hospital Name: " + name + " | Location: " + location + " | Years since inspection: " + yearsSinceInspection;
    }
}

