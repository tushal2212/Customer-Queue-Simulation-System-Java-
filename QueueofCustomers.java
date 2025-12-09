import java.util.LinkedList;
import java.util.Queue;

public class QueueofCustomers {
    private Queue<Customer> customerQueue;

    public QueueofCustomers() {
        customerQueue = new LinkedList<>();
    }

    public void addCustomer(Customer customer) {
        customerQueue.offer(customer);
    }

    public Customer removeCustomer() {
        return customerQueue.poll();
    }

    public Customer removeCustomerById(String customerId) {
        for (Customer customer : customerQueue) {
            if (customer.getCustomerId().equals(customerId)) {
                customerQueue.remove(customer);
                return customer;
            }
        }
        return null;
    }


    public Queue<Customer> getQueue() {
        return customerQueue;
    }
}
