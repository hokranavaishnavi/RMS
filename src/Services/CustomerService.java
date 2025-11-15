package Services;

import Model.Customer;
import exception.AllException;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class CustomerService {
    private Map<Integer, Customer> customers = new HashMap<>();

    // Create
    public void addCustomer(Customer customer) {
        if (customers.containsKey(customer.getId())) {
            throw new AllException.DuplicateEntryException("Customer with id " + customer.getId() + " already exists.");
        }
        customers.put(customer.getId(), customer);
    }

    // Read
    public Collection<Customer> getAllCustomers() {
        return customers.values();
    }

    // Update
    public void updateCustomer(int id, Customer newCustomer) {
        if (!customers.containsKey(id)) {
            throw new AllException.ResourceNotFoundException("Customer with id " + id + " not found.");
        }
        customers.put(id, newCustomer);
    }

    // Delete
    public void deleteCustomer(int id) {
        if (customers.remove(id) == null) {
            throw new AllException.ResourceNotFoundException("Customer with id " + id + " not found.");
        }
    }

}
