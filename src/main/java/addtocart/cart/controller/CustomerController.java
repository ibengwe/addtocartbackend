package addtocart.cart.controller;

import addtocart.cart.model.Customer;
import addtocart.cart.repository.CustomerRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/customers")
@CrossOrigin
public class CustomerController {

    private final CustomerRepository customerRepository;
    public CustomerController(CustomerRepository customerRepository) { this.customerRepository = customerRepository; }


    @PostMapping
    public Customer create(@RequestBody Customer customer) { return customerRepository.save(customer); }


    @GetMapping
    public List<Customer> all() { return customerRepository.findAll(); }
}
