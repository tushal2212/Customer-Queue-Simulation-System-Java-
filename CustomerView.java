import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class CustomerView extends JFrame {
    private Manager manager;

    private JTextArea logTextArea;
    private JList<Customer> customerList;
    private JList<Parcel> parcelList;
    private JLabel currentParcelLabel;

    private JButton collectParcelButton;
    private JButton viewLogButton;

    public CustomerView(Manager manager) {
        this.manager = manager;
        this.setTitle("Customer Portal");
        this.setSize(600, 400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        logTextArea = new JTextArea(10, 40);
        logTextArea.setEditable(false);

        customerList = new JList<>(new DefaultListModel<>());
        parcelList = new JList<>(new DefaultListModel<>());

        currentParcelLabel = new JLabel("Current Parcel: ");

        collectParcelButton = new JButton("Collect Parcel");
        viewLogButton = new JButton("View Log");

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(1, 2));
        panel.add(new JScrollPane(customerList));
        panel.add(new JScrollPane(parcelList));

        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new GridLayout(3, 1));
        controlPanel.add(collectParcelButton);
        controlPanel.add(viewLogButton);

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

    public void setCollectParcelButtonListener(ActionListener listener) {
        collectParcelButton.addActionListener(listener);
    }

    public void setViewLogButtonListener(ActionListener listener) {
        viewLogButton.addActionListener(listener);
    }

    public void updateLog(String log) {
        logTextArea.append(log + "\n");
    }

    public Parcel getSelectedParcel() {
        return parcelList.getSelectedValue();
    }
}
