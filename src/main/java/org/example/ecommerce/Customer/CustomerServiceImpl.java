package org.example.ecommerce.Customer;

import org.example.ecommerce.exception.CustomerNotFoundException;
import org.example.ecommerce.exception.EmailAlreadyExistsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    public CustomerServiceImpl(CustomerRepository customerRepository, PasswordEncoder passwordEncoder) {
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<Customer> findAll() {
        return customerRepository.findAll();
    }
    @Override
    public Customer findById(long id) {
        return customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException("No customer found with id " + id));
    }
    @Override
    public Customer registerCustomer(String firstName, String lastName, String email, String password) {
        boolean emailExists = customerRepository.existsByEmail(email);
        if(emailExists){
            throw new EmailAlreadyExistsException("That email already exists");
        }

        String hashedPassword = passwordEncoder.encode(password);

        Customer customer = new Customer(firstName, lastName, email, hashedPassword);
        return customerRepository.save(customer);
    }


}


