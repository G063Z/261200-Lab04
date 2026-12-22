// 680610827 Teeraphart Promjit
public class HealthRecord {
    // Instance variable: stores the height of each individual object
    private int height;

    // Class constants (static final): shared fixed limits for valid height values
    private static final int MIN_PERMITTED_HEIGHT = 30;
    private static final int MAX_PERMITTED_HEIGHT = 275;
    private static final int DEFAULT_HEIGHT = 165;

    // Static variables: shared across all HealthRecord objects to track tallest and shortest heights
    private static int tallestHeight = MIN_PERMITTED_HEIGHT;
    private static int shotestHeight = MAX_PERMITTED_HEIGHT;

    // Constructor: initializes a new HealthRecord object using setHeight() for validation
    public HealthRecord(int height) {
        this.setHeight(height);
    }

    // Getter: returns this object's height
    public int getHeight() {
        return height;
    }

    // Setter: validates height and updates tallest/shortest height records
    public void setHeight(int height) {
        // Checking range height (must be between MIN_PERMITTED_HEIGHT and MAX_PERMITTED_HEIGHT)
        if (height >= MIN_PERMITTED_HEIGHT && height <= MAX_PERMITTED_HEIGHT)
            this.height = height;
        else
            this.height = DEFAULT_HEIGHT; // Use default height if input is out of range

        // Updating tallest height if this height is greater than the current tallest
        if (this.height > tallestHeight) {
            tallestHeight = this.height;
        }
        // Updating shortest height if this height is less than the current shortest
        if (this.height < shotestHeight) {
            shotestHeight = this.height;
        }
    }

    // Static getter: returns the tallest height recorded across all objects
    public static int getTallestHeight() {
        return tallestHeight;
    }

    // Static getter: returns the shortest height recorded across all objects
    public static int getShortestHeight() {
        return shotestHeight;
    }

    // Instance method: returns a formatted string of this object's height
    public String getDetails() {
        return "Height (cm): " + getHeight();
    }

    // Static method: returns a formatted summary of the tallest and shortest heights across the class
    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight();
    }

}
