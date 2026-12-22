// Surapat Busaba 680610798

public class HealthRecord {
    private int height;
    private boolean initialized = false;

    private static final int MIN_PERMITTED_HEIGHT = 30;
    private static final int MAX_PERMITTED_HEIGHT = 275;
    private static final int DEFAULT_HEIGHT = 165;

    private static int tallestHeight = MIN_PERMITTED_HEIGHT;
    private static int shortestHeight = MAX_PERMITTED_HEIGHT;
    private static int counter = 0;         // count number of objects
    private static double averageHeight = 0.0; // track average height

    public HealthRecord(int height) {
        setHeight(height);
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        int previousHeight = this.height;

        if (MIN_PERMITTED_HEIGHT <= height && height <= MAX_PERMITTED_HEIGHT) {
            this.height = height;
        } else {
            this.height = DEFAULT_HEIGHT;
        }

        if (this.height > tallestHeight) {
            tallestHeight = this.height;
        }
        if (this.height < shortestHeight) {
            shortestHeight = this.height;
        }

        // Update average using y' = (y*n + x)/(n+1) on first entry,
        // or adjust in-place if setHeight() is called again on an existing record.
        if (!initialized) {
            averageHeight = (averageHeight * counter + this.height) / (counter + 1);
            counter++;
            initialized = true;
        } else if (counter > 0) {
            averageHeight = (averageHeight * counter - previousHeight + this.height) / counter;
        }
    }

    public static int getTallestHeight() {
        return tallestHeight;
    }

    public static int getShortestHeight() {
        return shortestHeight;
    }

    public static double getAverageHeight() {
        return averageHeight;
    }

    public String getDetails() {
        return "Height (cm): " + getHeight();
    }

    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight() + "\n" +
                "The average height (cm): " + getAverageHeight();
    }

    public static void displayClassDetails() {
        System.out.println(getClassDetails());
    }
}