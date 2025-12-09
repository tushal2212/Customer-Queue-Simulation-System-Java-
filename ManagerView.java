import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
public class ManagerView extends JFrame {
    private Manager manager;

    private JTextArea logTextArea;
    private JList<Customer> customerList;
    private JList<Parcel> parcelList;
    private JLabel currentParcelLabel;

    private JButton processParcelButton;
    private JButton addCustomerButton;
    private JButton removeCustomerButton;
    private JButton addParcelButton;
    private JButton viewLogButton;
    private JButton saveLogButton;
    private JButton displayCustomersButton;
    private JButton displayParcelsButton;

    public ManagerView(Manager manager) {
        this.manager = manager;
        this.setTitle("Parcel Management System");
        this.setSize(600, 400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        logTextArea = new JTextArea(10, 40);
        logTextArea.setEditable(false);

        customerList = new JList<>(new DefaultListModel<>());
        parcelList = new JList<>(new DefaultListModel<>());

        currentParcelLabel = new JLabel("Current Parcel: ");

        processParcelButton = new JButton("Process Parcel");
        addCustomerButton = new JButton("Add Customer");
        removeCustomerButton = new JButton("Remove Customer");
        addParcelButton = new JButton("Add Parcel");
        viewLogButton = new JButton("View Log");
        saveLogButton = new JButton("Save Log");
        displayCustomersButton = new JButton("Display Customers");
        displayParcelsButton = new JButton("Display Parcels");
        // Add components to panels
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(1, 2));
        panel.add(new JScrollPane(customerList));
        panel.add(new JScrollPane(parcelList));

        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new GridLayout(6, 1));
        controlPanel.add(addCustomerButton);
        controlPanel.add(removeCustomerButton);
        controlPanel.add(processParcelButton);
        controlPanel.add(addParcelButton);
        controlPanel.add(viewLogButton);
        controlPanel.add(saveLogButton);
        controlPanel.add(displayCustomersButton);
        controlPanel.add(displayParcelsButton);

        this.add(panel, BorderLayout.CENTER);
        this.add(controlPanel, BorderLayout.EAST);
        this.add(currentParcelLabel, BorderLayout.NORTH);
        this.add(new JScrollPane(logTextArea), BorderLayout.SOUTH);
    }

    public void updateCustomerList(Customer[] customers) {
        DefaultListModel<Customer> model = (DefaultListModel<Customer>) customerList.getModel();
        model.clear();
        for (Customer customer : customers) {
            model.addElement(customer);
        }
    }

    public void updateParcelList(Parcel[] parcels) {
        DefaultListModel<Parcel> model = (DefaultListModel<Parcel>) parcelList.getModel();
        model.clear();
        for (Parcel parcel : parcels) {
            model.addElement(parcel);
        }
    }

    public void updateCurrentParcel(Parcel parcel) {
        currentParcelLabel.setText("Current Parcel: " + parcel);
    }

    public void setProcessParcelButtonListener(ActionListener listener) {
        processParcelButton.addActionListener(listener);
    }

    public void setAddCustomerButtonListener(ActionListener listener) {
        addCustomerButton.addActionListener(listener);
    }

    public void setRemoveCustomerButtonListener(ActionListener listener) {
        removeCustomerButton.addActionListener(listener);
    }

    public void setAddParcelButtonListener(ActionListener listener) {
        addParcelButton.addActionListener(listener);
    }

    public void setViewLogButtonListener(ActionListener listener) {
        viewLogButton.addActionListener(listener);
    }

    public void setSaveLogButtonListener(ActionListener listener) {
        saveLogButton.addActionListener(listener);
    }
    public void setDisplayCustomersButtonListener(ActionListener listener) {
        displayCustomersButton.addActionListener(listener);
    }

    public void setDisplayParcelsButtonListener(ActionListener listener) {
        displayParcelsButton.addActionListener(listener);
    }

    public void updateLog(String log) {
        logTextArea.append(log + "\n");
    }
}
