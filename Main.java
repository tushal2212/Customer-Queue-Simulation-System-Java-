public class Main {
    public static void main(String[] args) {
        Manager manager = new Manager();
        ManagerView managerView = new ManagerView(manager);
        CustomerView customerView = new CustomerView(manager);

        ManagerController controller = new ManagerController(manager, managerView, customerView);

        managerView.setVisible(true);
        customerView.setVisible(true);
    }
}
