import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class ManagerController {
    private Manager model;
    private ManagerView view;
    private CustomerView customerView;

    public ManagerController(Manager model, ManagerView view, CustomerView customerView) {
        this.model = model;
        this.view = view;
        this.customerView = customerView;


        this.view.setProcessParcelButtonListener(e -> {
            String parcelId = JOptionPane.showInputDialog("Enter Parcel ID to process:");
            Parcel parcel = model.getParcelMap().getParcel(parcelId);
            if (parcel != null) {

                Worker worker = new Worker();
                worker.processParcel(parcel);
                view.updateParcelList(model.getAllParcels());
                JOptionPane.showMessageDialog(view, "Parcel " + parcelId + " has been processed and is ready for collection.");
            } else {
                JOptionPane.showMessageDialog(view, "Parcel " + parcelId + " not found.");
            }
        });

        this.view.setAddCustomerButtonListener(e -> {
            String customerId = JOptionPane.showInputDialog("Enter Customer ID:");
            String name = JOptionPane.showInputDialog("Enter Customer Name:");
            model.addCustomer(customerId, name);
            view.updateCustomerList(model.getCustomerQueue());
        });

        this.view.setRemoveCustomerButtonListener(e -> {
            String customerId = JOptionPane.showInputDialog("Enter Customer ID to remove:");
            model.removeCustomer(customerId);
            view.updateCustomerList(model.getCustomerQueue());
        });

        this.view.setAddParcelButtonListener(e -> {
            String parcelId = JOptionPane.showInputDialog("Enter Parcel ID:");
            double weight = Double.parseDouble(JOptionPane.showInputDialog("Enter Parcel Weight:"));
            String destination = JOptionPane.showInputDialog("Enter Destination:");
            model.addParcel(parcelId, weight, destination);
            view.updateParcelList(model.getAllParcels());
        });

        this.view.setViewLogButtonListener(e -> {
            String logContent = Log.getInstance().getLogContent();
            view.updateLog(logContent);
        });

        this.view.setSaveLogButtonListener(e -> {
            model.saveLog();
            JOptionPane.showMessageDialog(view, "Log saved successfully!");
        });

        this.customerView.setCollectParcelButtonListener(e -> {
            String parcelId = JOptionPane.showInputDialog("Enter Parcel ID to collect:");
            String customerId = JOptionPane.showInputDialog("Enter Customer ID:");

            model.collectParcel(parcelId, customerId);
            JOptionPane.showMessageDialog(customerView, "Parcel collected successfully!");

            customerView.updateParcelList(model.getParcelMap().getAllParcels().values().toArray(new Parcel[0]));
        });
        this.customerView.setViewLogButtonListener(e -> {
            String logContent = Log.getInstance().getLogContent();
            customerView.updateLog(logContent);
        });
        this.view.setDisplayCustomersButtonListener(e -> {
            view.updateCustomerList(model.getCustomerQueue());
        });
        this.view.setDisplayParcelsButtonListener(e -> {
            Parcel[] parcels = model.getParcelMap().getAllParcels().values().toArray(new Parcel[0]);
            view.updateParcelList(parcels);
        });


    }
}

