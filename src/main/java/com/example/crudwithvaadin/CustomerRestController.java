package com.example.crudwithvaadin;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST API for customers. Uses the same CustomerRepository as the Vaadin UI,
 * so both work on the same data.
 *
 * @author Mohamed Ayad
 */
@RestController
@RequestMapping("/api/customers")
public class CustomerRestController {

    private final CustomerRepository repository;

    public CustomerRestController(CustomerRepository repository) {
        this.repository = repository;
    }

    // GET /api/customers            -> all customers
    // GET /api/customers?name=John  -> customers whose first or last name contains "John"
    @GetMapping
    public List<Customer> getAll(@RequestParam(name = "name", required = false) String name) {
        if (name == null || name.isBlank()) {
            return repository.findAll();
        }
        return repository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name);
    }

    // GET /api/customers/{id} -> 200 OK or 404 Not Found
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getById(@PathVariable("id") Long id) {
        Customer customer = repository.findById(id).orElse(null);
        if (customer == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(customer);
    }

    // POST /api/customers -> 201 Created or 400 Bad Request
    @PostMapping
    public ResponseEntity<Customer> create(@RequestBody Customer data) {
        if (isInvalid(data)) {
            return ResponseEntity.badRequest().build();
        }
        Customer saved = repository.save(new Customer(data.getFirstName(), data.getLastName()));
        return ResponseEntity.created(URI.create("/api/customers/" + saved.getId())).body(saved);
    }

    // PUT /api/customers/{id} -> 200 OK, 400 Bad Request or 404 Not Found
    @PutMapping("/{id}")
    public ResponseEntity<Customer> update(@PathVariable("id") Long id, @RequestBody Customer data) {
        Customer customer = repository.findById(id).orElse(null);
        if (customer == null) {
            return ResponseEntity.notFound().build();
        }
        if (isInvalid(data)) {
            return ResponseEntity.badRequest().build();
        }
        customer.setFirstName(data.getFirstName());
        customer.setLastName(data.getLastName());
        return ResponseEntity.ok(repository.save(customer));
    }

    // DELETE /api/customers/{id} -> 204 No Content or 404 Not Found
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // A customer must have a first name and a last name
    private boolean isInvalid(Customer data) {
        return data == null
                || data.getFirstName() == null || data.getFirstName().isBlank()
                || data.getLastName() == null || data.getLastName().isBlank();
    }
}
