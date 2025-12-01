package newpharmapro;
import java.util.Scanner;
public class Newpharmapro {
    public static void main(String[] args) {
  Scanner scanner = new Scanner(System.in);
        // create pharmacist :
        Pharmacist pharmacist = new Pharmacist("Bilal Ahmed", "0501238067", "PH123456");
        // create pharmacy :
        Pharmacy pharmacy = new Pharmacy(" Pharmacy Pro ","reem", "6876","10E64");
        System.out.println("Welcome to " + pharmacy.getName() + "!");
        boolean running = true;
        while (running) { 
            System.out.println("\nSelect an option please :");
            System.out.println("1- Add Medicine");
            System.out.println("2- Remove Medicine");
            System.out.println("3- Display All Medicines");
            System.out.println("4- Exit");
            System.out.print("Enter your choice: ");
                //choices :
            int choice = scanner.nextInt();
            scanner.nextLine(); 
            switch (choice) {
                case 1:
                    System.out.print("Enter medicine name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter manufacturer: ");
                    String manufacturer = scanner.nextLine();

                    System.out.print("Enter price: ");
                    double price = scanner.nextDouble();

                    System.out.print("Enter stock quantity: ");
                    int stock = scanner.nextInt();

                    Medicine medicine = new Medicine(name, manufacturer, price, stock);
                    pharmacy.addMedicine(medicine);

                    System.out.println("Medicine added successfully!");
                    break;
           
                case 2:  
                    System.out.println("Available Medicines:");
                    for (int i = 0; i < pharmacy.getMedicines().size(); i++) {
                        System.out.println((i + 1) + ". " + pharmacy.getMedicines().get(i).getName());
                    }

                    System.out.print("Enter the number of the medicine to remove: ");
                    int medicineIndex = scanner.nextInt();

                    if (medicineIndex > 0 && medicineIndex <= pharmacy.getMedicines().size()) {
                        Medicine removedMedicine = pharmacy.getMedicines().get(medicineIndex - 1);
                        pharmacy.removeMedicine(removedMedicine);
                        System.out.println("Medicine removed successfully!");
                    } else {
                        System.out.println("Invalid choice.");
                    }  
                    break;

                case 3:  
                    System.out.println("Available Medicines:");
                    if (pharmacy.getMedicines().isEmpty()) {
                        System.out.println("No medicines available.");
                    } else {
                        for (Medicine med : pharmacy.getMedicines()) {
                            System.out.println(med);
                        }
                    }    
                    break;

                case 4:
                    running = false;
                    System.out.println("Exiting the system.");
                    break;

                default: 
                    System.out.println("Invalid choice , Please try again.");
            }
        }
                   scanner.close();
    }
}
