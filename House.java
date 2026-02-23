
import java.util.Scanner;

public class House {

    // variables store the home information
    private String homeModel;
    private String homeAddress;
    private int homeZipCode;

    // Method 1: Add Home
    // Saves the home information

    public String addHome(String homeModel, String homeAddress, int homeZipCode) {

        // Check for invalid input
        if (homeModel.isEmpty() || homeAddress.isEmpty() || homeZipCode <= 0) {
            return "Invalid home information.";
        }

        this.homeModel = homeModel;
        this.homeAddress = homeAddress;
        this.homeZipCode = homeZipCode;

        return "Home added successfully.";
    }

    // Method 2: Remove Home
    // Removes the home if info matches

    public String removeHome(String homeModel, String homeAddress, int homeZipCode) {

        if (this.homeModel != null &&
                this.homeModel.equals(homeModel) &&
                this.homeAddress.equals(homeAddress) &&
                this.homeZipCode == homeZipCode) {

            this.homeModel = null;
            this.homeAddress = null;
            this.homeZipCode = 0;

            return "Home removed successfully.";
        }

        return "Home information does not match.";
    }

    // Method 3: Display Home Info

    public String getFullHomeInfo() {

        if (homeModel == null) {
            return "No home on file.";
        }

        return "Model: " + homeModel +
                "\nAddress: " + homeAddress +
                "\nZIP Code: " + homeZipCode;
    }

    // MAIN METHOD (User Interaction)

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        House myHome = new House();

        // Ask the user to enter home information
        System.out.println("Enter the home model:");
        String model = input.nextLine();

        System.out.println("Enter the home address:");
        String address = input.nextLine();

        System.out.println("Enter the ZIP code:");
        int zip = input.nextInt();
        input.nextLine(); // clears the buffer

        // Call the addHome method
        System.out.println("\n" + myHome.addHome(model, address, zip));

        // Show stored information
        System.out.println("\n--- Stored Home Information ---");
        System.out.println(myHome.getFullHomeInfo());

        // Ask if the user wants to remove the home
        System.out.println("\nDo you want to remove this home? (yes/no)");
        String answer = input.nextLine();

        if (answer.equalsIgnoreCase("yes")) {

            // Ask them to re-enter info to confirm removal
            System.out.println("Re-enter the model to confirm:");
            String rModel = input.nextLine();

            System.out.println("Re-enter the address to confirm:");
            String rAddress = input.nextLine();

            System.out.println("Re-enter the ZIP to confirm:");
            int rZip = input.nextInt();

            System.out.println("\n" + myHome.removeHome(rModel, rAddress, rZip));
        }

        // Show final result
        System.out.println("\n--- Final Home Information ---");
        System.out.println(myHome.getFullHomeInfo());

        input.close();
    }
}