import javax.swing.*;
import java.util.Scanner;
import java.io.*;


public class Manager {
    private QueueofCustomers customerQueue;
    private ParcelMap parcelMap;
    private Worker worker;

    public Manager() {
        customerQueue = new QueueofCustomers();
        parcelMap = new ParcelMap();
        worker = new Worker();
        loadCustomers("C:\\Users\\tl22aaj\\OneDrive - University of Hertfordshire\\6COM2013 Software Architecture\\Part 2\\customers.txt");
        loadParcels("C:\\Users\\tl22aaj\\OneDrive - University of Hertfordshire\\6COM2013 Software Architecture\\Part 2\\parcels.txt");
    }

    public void loadCustomers(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println("Reading customer data: " + line);
                String[] data = line.split(" ");
                if (data.length == 4) {
                    String customerId = data[0];
                    String name = data[1] + " " + data[2];
                    double balance = Double.parseDouble(data[3]);
                    Customer customer = new Customer(customerId, name);
                    customerQueue.addCustomer(customer);
                    Log.getInstance().logEvent("Loaded customer: " + name + " with ID: " + customerId);
                }
            }
            System.out.println("Customers loaded successfully!");
        } catch (IOException e) {
            System.out.println("Error loading customers: " + e.getMessage());
        }
    }
    public Customer[] getCustomerQueue() {
        return customerQueue.getQueue().toArray(new Customer[0]);
    }

    public Parcel[] getAllParcels() {
        return parcelMap.getAllParcels().values().toArray(new Parcel[0]);
    }

    public void loadParcels(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println("Reading parcel data: " + line);
                String[] data = line.split(", ");
                if (data.length == 3) {
                    String parcelId = data[0].trim();
                    double weight = Double.parseDouble(data[1].trim());
                    String destination = data[2].trim();
                    Parcel parcel = new Parcel(parcelId, weight, destination);
                    parcelMap.addParcel(parcel);
                    Log.getInstance().logEvent("Loaded parcel: " + parcelId + " with weight: " + weight + " and destination: " + destination);
                }
            }
            System.out.println("Parcels loaded successfully!");
        } catch (IOException e) {
            System.out.println("Error loading parcels: " + e.getMessage());
        }
    }




    public void addCustomer(String customerId, String name) {
        Customer customer = new Customer(customerId, name);
        customerQueue.addCustomer(customer);
        Log.getInstance().logEvent("Added customer: " + customer.getName());  // Log the event
        saveCustomerToFile(customer);
        System.out.println("Customer added successfully!");
    }

    private void saveCustomerToFile(Customer customer) {
        try (FileWriter writer = new FileWriter("C:\\Users\\tl22aaj\\OneDrive - University of Hertfordshire\\6COM2013 Software Architecture\\Part 2\\customers.txt", true)) {
            writer.write(customer.getCustomerId() + " " + customer.getName() + " " + "0.0\n");  // Assuming balance is 0.0 initially
            System.out.println("Customer saved to file.");
        } catch (IOException e) {
            System.out.println("Error saving customer to file: " + e.getMessage());
        }
    }

    public void removeCustomer(String customerId) {
        Customer customer = customerQueue.removeCustomerById(customerId);
        if (customer != null) {
            Log.getInstance().logEvent("Removed customer: " + customer.getName());  // Log the event
            System.out.println("Customer removed successfully!");
        } else {
            System.out.println("Customer with ID " + customerId + " not found.");
        }
    }

    public void processParcel() {
        Customer customer = customerQueue.removeCustomer();
        if (customer != null) {
            Parcel parcel = parcelMap.getAllParcels().values().stream()
                    .filter(p -> !p.isProcessed())
                    .findFirst()
                    .orElse(null);

            if (parcel != null) {
                double fee = worker.calculateFee(parcel);
                worker.processParcel(parcel);
                Log.getInstance().logEvent("Processed parcel " + parcel.getParcelId() + " for customer " + customer.getName() + ". Fee: " + fee);
                System.out.println("Parcel processed successfully for " + customer.getName() + ". Fee: " + fee);
            } else {
                System.out.println("No unprocessed parcels available.");
            }
        } else {
            System.out.println("No customers in the queue.");
        }
    }

    public void addParcel(String parcelId, double weight, String destination) {
        Parcel parcel = new Parcel(parcelId, weight, destination);
        parcelMap.addParcel(parcel);
        Log.getInstance().logEvent("Added parcel: " + parcelId + " with weight: " + weight + " and destination: " + destination);
        saveParcelToFile(parcel);
        System.out.println("Parcel added successfully!");
    }

    private void saveParcelToFile(Parcel parcel) {
        try (FileWriter writer = new FileWriter("C:\\Users\\tl22aaj\\OneDrive - University of Hertfordshire\\6COM2013 Software Architecture\\Part 2\\parcels.txt", true)) {
            writer.write(parcel.getParcelId() + ", " + parcel.getWeight() + ", " + parcel.getDestination() + "\n");
            System.out.println("Parcel saved to file.");
        } catch (IOException e) {
            System.out.println("Error saving parcel to file: " + e.getMessage());
        }
    }



    public void findParcel(String parcelId) {
        Parcel parcel = parcelMap.getParcel(parcelId);
        if (parcel != null) {
            System.out.println("Parcel found: " + parcel);
            Log.getInstance().logEvent("Found parcel: " + parcel);  // Log the event
        } else {
            System.out.println("Parcel with ID " + parcelId + " not found.");
        }
    }
    public Parcel getParcel(String parcelId) {
        return parcelMap.getParcel(parcelId);
    }
    public void collectParcel(String parcelId, String customerId) {
        Parcel parcel = parcelMap.getParcel(parcelId);

        if (parcel != null) {
            Log.getInstance().logEvent("Collecting parcel " + parcelId + " for customer " + customerId);
            Log.getInstance().logEvent("Parcel " + parcelId + " ready for collection: " + parcel.isReadyForCollection());

            if (parcel.isReadyForCollection()) {
                Log.getInstance().logEvent("Parcel " + parcelId + " collected by customer " + customerId);
            } else {
                JOptionPane.showMessageDialog(null, "Parcel " + parcelId + " is not ready for collection.");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Parcel " + parcelId + " not found.");
        }
    }

    public ParcelMap getParcelMap() {
        return parcelMap;
    }
    public Customer getCustomer(String customerId) {
        for (Customer customer : customerQueue.getQueue()) {
            if (customer.getCustomerId().equals(customerId)) {
                return customer;
            }
        }
        return null;
    }

    public void saveLog() {
        Log.getInstance().saveLogToFile("C:\\Users\\tl22aaj\\OneDrive - University of Hertfordshire\\6COM2013 Software Architecture\\Part 2\\log.txt");
    }

    public static void main(String[] args) {
        Manager manager = new Manager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Parcel Management System ---");
            System.out.println("1. Add Customer");
            System.out.println("2. Remove Customer");
            System.out.println("3. Process Next Parcel");
            System.out.println("4. Find Parcel by ID");
            System.out.println("5. Collect Parcel");
            System.out.println("6. Add Parcel");
            System.out.println("7. Display All Customers");
            System.out.println("8. Display All Parcels");
            System.out.println("9. View Log");
            System.out.println("10. Save Log");
            System.out.println("11. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Customer ID: ");
                    String customerId = scanner.nextLine();
                    System.out.print("Enter Customer Name: ");
                    String name = scanner.nextLine();
                    manager.addCustomer(customerId, name);
                    break;
                case 2:
                    System.out.print("Enter Customer ID to remove: ");
                    String removeId = scanner.nextLine();
                    manager.removeCustomer(removeId);
                    break;
                case 3:
                    manager.processParcel();
                    break;
                case 4:
                    System.out.print("Enter Parcel ID to find: ");
                    String parcelId = scanner.nextLine();
                    manager.findParcel(parcelId);
                    break;
                case 5:
                    System.out.print("Enter Parcel ID: ");
                    String collectParcelId = scanner.nextLine();
                    System.out.print("Enter Customer ID: ");
                    String collectCustomerId = scanner.nextLine();
                    manager.collectParcel(collectParcelId, collectCustomerId);
                    break;
                case 6:
                    // Add parcel
                    System.out.print("Enter Parcel ID: ");
                    String parcelIdInput = scanner.nextLine();
                    System.out.print("Enter Weight: ");
                    double weight = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Enter Destination: ");
                    String destination = scanner.nextLine();
                    manager.addParcel(parcelIdInput, weight, destination);
                    break;

                case 7:
                    System.out.println("Customers in queue:");
                    manager.customerQueue.getQueue().forEach(System.out::println);
                    break;
                case 8:
                    System.out.println("All Parcels:");
                    manager.parcelMap.getAllParcels().values().forEach(System.out::println);
                    break;
                case 10:
                    manager.saveLog();
                    break;
                case 11:
                    System.out.println("Exiting the system. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

}

