// Surapat Busaba 680610798

public class Lab04 {
    public static void main(String[] args) {
        HealthRecord student1 = new HealthRecord(120);
        HealthRecord student2 = new HealthRecord(55);
        HealthRecord student3 = new HealthRecord(280); // invalid -> 165

        // Display individual records
        System.out.println(student1.getDetails()); // Expected: 120
        System.out.println(student2.getDetails()); // Expected: 55
        System.out.println(student3.getDetails()); // Expected: 165

        // Display class statistics
        HealthRecord.displayClassDetails();
        // Expected: tallest=165 (or 120 if adjusted), shortest=55, average=(120+55+165)/3 = 113.333...
    }
}