package com.hthfood.customerservice.service;

import com.hthfood.customerservice.model.Customer;
import com.hthfood.customerservice.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true)
    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Customer findById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Khong tim thay khach hang id = " + id));
    }

    @Transactional
    public Customer create(Customer customer) {
        customer.setPassword(passwordEncoder.encode(customer.getPassword()));
        return customerRepository.save(customer);
    }

    @Transactional
    public Customer update(Long id, Customer payload) {
        Customer existing = findById(id);
        existing.setFullName(payload.getFullName());
        existing.setPhone(payload.getPhone());
        if (payload.getPassword() != null && !payload.getPassword().isBlank()) {
            existing.setPassword(passwordEncoder.encode(payload.getPassword()));
        }
        return customerRepository.save(existing);
    }

    @Transactional
    public void delete(Long id) {
        customerRepository.deleteById(id);
    }
}
