import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.util.HashMap;

public class CommunityEssentialsGUI extends JFrame {
    private RegistryService registry;
    private InventoryService inventory;
    private PriorityPolicy priorityPolicy;
    private QuotaPolicy quotaPolicy;
    private IssuanceService issuanceService;

    public CommunityEssentialsGUI() {
        registry = new RegistryService();
        inventory = new InventoryService();
        priorityPolicy = new PriorityPolicy();
        quotaPolicy = new QuotaPolicy();
        issuanceService = new IssuanceService(inventory, quotaPolicy);

        setTitle("Community Essentials Lite");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(7, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        String[] options = {
            "Register Household",
            "Add Donation (Stock In)",
            "View Inventory",
            "Compute Priority for a Household",
            "Issue Items to a Household",
            "View Reports",
            "Exit"
        };

        for (String option : options) {
            JButton button = new JButton(option);
            button.addActionListener(e -> handleAction(option));
            panel.add(button);
        }

        add(panel);
    }

    private void handleAction(String option) {
        switch (option) {
            case "Register Household":
                registerHouseholdDialog();
                break;
            case "Add Donation (Stock In)":
                addDonationDialog();
                break;
            case "View Inventory":
                JOptionPane.showMessageDialog(this, inventory.snapshot().toString());
                break;
            case "Compute Priority for a Household":
                computePriorityDialog();
                break;
            case "Issue Items to a Household":
                issueItemsDialog();
                break;
            case "View Reports":
                JOptionPane.showMessageDialog(this,
                        "Issuances: " + issuanceService.allIssuances() +
                        "\nInventory: " + inventory.snapshot());
                break;
            case "Exit":
                System.exit(0);
                break;
        }
    }

    private void registerHouseholdDialog() {
        JTextField idField = new JTextField();
        JTextField membersField = new JTextField();
        JCheckBox infantBox = new JCheckBox("Has Infant");
        JCheckBox elderlyBox = new JCheckBox("Has Elderly");
        JCheckBox medicalBox = new JCheckBox("Has Medical");

        Object[] fields = {
            "Household ID:", idField,
            "Members Count:", membersField,
            infantBox,
            elderlyBox,
            medicalBox
        };

        int result = JOptionPane.showConfirmDialog(this, fields, "Register Household", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            Household h = new Household(
                idField.getText(),
                Integer.parseInt(membersField.getText()),
                infantBox.isSelected(),
                elderlyBox.isSelected(),
                medicalBox.isSelected()
            );
            registry.register(h);
            JOptionPane.showMessageDialog(this, "Household registered successfully!");
        }
    }

    private void addDonationDialog() {
        JTextField donationIdField = new JTextField();
        JTextField donorNameField = new JTextField();
        JTextField categoryField = new JTextField();
        JTextField qtyField = new JTextField();

        Object[] fields = {
            "Donation ID:", donationIdField,
            "Donor Name:", donorNameField,
            "Category:", categoryField,
            "Quantity:", qtyField
        };

        int result = JOptionPane.showConfirmDialog(this, fields, "Add Donation", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            HashMap<String, Integer> items = new HashMap<>();
            items.put(categoryField.getText(), Integer.parseInt(qtyField.getText()));
            Donation d = new Donation(donationIdField.getText(), donorNameField.getText(), items);
            inventory.addDonation(d);
            JOptionPane.showMessageDialog(this, "Donation added successfully!");
        }
    }

    private void computePriorityDialog() {
        String hid = JOptionPane.showInputDialog(this, "Enter Household ID:");
        Household h = registry.find(hid);
        if (h != null) {
            int score = priorityPolicy.score(h);
            JOptionPane.showMessageDialog(this, "Priority Score: " + score);
        } else {
            JOptionPane.showMessageDialog(this, "Household not found!");
        }
    }

    private void issueItemsDialog() {
        String hid = JOptionPane.showInputDialog(this, "Enter Household ID:");
        Household h = registry.find(hid);
        if (h == null) {
            JOptionPane.showMessageDialog(this, "Household not found!");
            return;
        }

        JTextField categoryField = new JTextField();
        JTextField qtyField = new JTextField();

        Object[] fields = {
            "Category:", categoryField,
            "Quantity:", qtyField
        };

        int result = JOptionPane.showConfirmDialog(this, fields, "Issue Items", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            HashMap<String, Integer> req = new HashMap<>();
            req.put(categoryField.getText(), Integer.parseInt(qtyField.getText()));
            Issuance issuance = issuanceService.issueItems(h, req, LocalDate.now());
            JOptionPane.showMessageDialog(this, "Issuance Done:\n" + issuance);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CommunityEssentialsGUI().setVisible(true));
    }
}
