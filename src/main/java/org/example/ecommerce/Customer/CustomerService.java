package org.example.ecommerce.Customer;

import java.util.List;

public interface CustomerService {
    Customer findById(long id);
    List<Customer> findAll();
    Customer registerCustomer(
            String firstName,
            String lastName,
            String email,
            String password);

}
