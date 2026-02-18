// this project made by 1- Hamza Basem 2- Baraa Yousef
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Scanner;

public class mainClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        RegistryService registry = new RegistryService();
        InventoryService inventory = new InventoryService();
        PriorityPolicy priorityPolicy = new PriorityPolicy();
        QuotaPolicy quotaPolicy = new QuotaPolicy();
        IssuanceService issuanceService = new IssuanceService(inventory, quotaPolicy);

        int choice;
        do {
            System.out.println("\n=== COMMUNITY ESSENTIALS LITE ===");
            System.out.println("1. Register Household");
            System.out.println("2. Add Donation (Stock In)");
            System.out.println("3. View Inventory");
            System.out.println("4. Compute Priority for a Household");
            System.out.println("5. Issue Items to a Household");
            System.out.println("6. View Reports (Issuances / Low Stock)");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 
            switch (choice) {
                case 1:
                    System.out.print("Enter Household ID: ");
                    String hid = sc.nextLine();
                    System.out.print("Enter members count: ");
                    int members = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Has infant (true/false): ");
                    boolean infant = sc.nextBoolean();
                    System.out.print("Has elderly (true/false): ");
                    boolean elderly = sc.nextBoolean();
                    System.out.print("Has medical (true/false): ");
                    boolean medical = sc.nextBoolean();

                    Household h = new Household(hid, members, infant, elderly, medical);
                    registry.register(h);
                    break;

                case 2:
                    System.out.print("Enter Donation ID: ");
                    String did = sc.nextLine();
                    System.out.print("Enter Donor Name: ");
                    String donor = sc.nextLine();

                    HashMap<String, Integer> items = new HashMap<>();
                    System.out.print("Enter number of categories: ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    for (int i = 0; i < n; i++) {
                        System.out.print("Category name: ");
                        String cat = sc.nextLine();
                        System.out.print("Quantity: ");
                        int qty = sc.nextInt();
                        sc.nextLine();
                        items.put(cat, qty);
                    }

                    Donation d = new Donation(did, donor, items);
                    inventory.addDonation(d);
                    break;

                case 3:
                    System.out.println("Inventory Snapshot: " + inventory.snapshot());
                    break;

                case 4:
                    System.out.print("Enter Household ID: ");
                    String phid = sc.nextLine();
                    Household ph = registry.find(phid);
                    if (ph != null) {
                        System.out.println("Priority Score: " + priorityPolicy.score(ph));
                    }
                    break;

                case 5:
                    System.out.print("Enter Household ID: ");
                    String ihid = sc.nextLine();
                    Household ih = registry.find(ihid);
                    if (ih == null) {
                        System.out.println("Household not found!");
                        break;
                    }

                    HashMap<String, Integer> req = new HashMap<>();
                    System.out.print("Enter number of categories to issue: ");
                    int m = sc.nextInt();
                    sc.nextLine();
                    for (int i = 0; i < m; i++) {
                        System.out.print("Category name: ");
                        String cat = sc.nextLine();
                        System.out.print("Quantity: ");
                        int qty = sc.nextInt();
                        sc.nextLine();
                        req.put(cat, qty);
                    }

                    Issuance issuance = issuanceService.issueItems(ih, req, LocalDate.now());
                    System.out.println("Issuance Done: " + issuance);
                    break;

                case 6:
                    System.out.println("All Issuances: " + issuanceService.allIssuances());
                    System.out.println("Low Stock Report: " + inventory.snapshot()); 
                    break;

                case 7:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 7);

        sc.close();
    }
}
