import java.util.ArrayList;

public class House {

    // Instance variables for a single house
    private String modelName;
    private String streetAddress;
    private int zipCode;

    // Static list to store all houses
    private static ArrayList<House> inventory = new ArrayList<>();

    // Constructor
    public House(String modelName, String streetAddress, int zipCode) {
        this.modelName = modelName;
        this.streetAddress = streetAddress;
        this.zipCode = zipCode;
    }

    // Method to add a new house to the inventory
    public static String addNewHouse(String modelName, String streetAddress, int zipCode) {
        if (!isValidHouse(modelName, streetAddress, zipCode)) {
            return "Error: Invalid house details provided.";
        }

        inventory.add(new House(modelName, streetAddress, zipCode));
        return "Success: House added to inventory.";
    }

    // Method to update existing house information
    public static String updateHouse(String oldModel, String oldAddress, int oldZip,
            String newModel, String newAddress, int newZip) {
        for (House house : inventory) {
            if (house.modelName.equals(oldModel) &&
                    house.streetAddress.equals(oldAddress) &&
                    house.zipCode == oldZip) {

                house.modelName = newModel;
                house.streetAddress = newAddress;
                house.zipCode = newZip;
                return "Success: House information updated.";
            }
        }
        return "Error: House not found.";
    }

    // Method to remove a house from inventory
    public static String removeHouse(String modelName, String streetAddress, int zipCode) {
        for (House house : inventory) {
            if (house.modelName.equals(modelName) &&
                    house.streetAddress.equals(streetAddress) &&
                    house.zipCode == zipCode) {

                inventory.remove(house);
                return "Success: House removed from inventory.";
            }
        }
        return "Error: House not found.";
    }

    // Method to display all houses
    public static void showAllHouses() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }

        System.out.println("\nCURRENT HOUSE INVENTORY");
        System.out.println();
        for (House house : inventory) {
            System.out.println("Model: " + house.modelName);
            System.out.println("Address: " + house.streetAddress);
            System.out.println("ZIP Code: " + house.zipCode);
            System.out.println("---------------------------------");
        }
    }

    // Helper method to validate house details
    private static boolean isValidHouse(String modelName, String streetAddress, int zipCode) {
        return modelName != null && !modelName.isEmpty() &&
                streetAddress != null && !streetAddress.isEmpty() &&
                zipCode > 0;
    }

    // main method to demonstrate functionality
    public static void main(String[] args) {

        // Add some sample houses
        System.out.println(addNewHouse("Modern Villa", "123 West Kings Hwy", 78212));
        System.out.println(addNewHouse("Colonial Home", "321 East Queen Ave", 78121));

        // Display all houses
        showAllHouses();

        // Update a house
        System.out.println("\nUpdating Modern Villa.....");
        System.out.println(updateHouse("Modern Villa", "123 West Kings Hwy", 78212,
                "Modern Deluxe Villa", "123 West Kings Hwy", 78212));

        // Display after update
        showAllHouses();

        // Remove a house
        System.out.println("\nRemoving Colonial Home.....");
        System.out.println(removeHouse("Colonial Home", "321 East Queen Ave", 78121));

        // Display final inventory
        showAllHouses();
    }
}