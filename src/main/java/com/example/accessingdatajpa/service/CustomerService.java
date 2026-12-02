package com.example.accessingdatajpa.service;

import com.example.accessingdatajpa.dto.CustomerDTO;
import com.example.accessingdatajpa.mapper.CustomerMapper;
import com.example.accessingdatajpa.model.Customer;
import com.example.accessingdatajpa.expections.EmailNotValidException;
import com.example.accessingdatajpa.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository cr;

    @Autowired
    private CustomerMapper cm;

    public List<CustomerDTO> getAllCustomers(){
        List<Customer> c = cr.findAll();
        //return c.stream().map(customer -> new CustomerDTO(customer.getFirstName(), customer.getLastName(), customer.getEmail(), customer.getI())).toList();
        return cm.toDTO(c);
    }


    public CustomerDTO getCustomer(long id) {
        Customer c = cr.findById(id);
        //return new CustomerDTO(c.getFirstName(), c.getLastName(), c.getEmail(), c.getI());
        return cm.toDTO(c);
    }

    public List<CustomerDTO> getCustomerByLastName(String lastName) {
        List<Customer> c = cr.findByLastName(lastName);
        //return c.stream().map(customer -> new CustomerDTO(customer.getFirstName(), customer.getLastName(), customer.getEmail(), customer.getI())).toList();
        return cm.toDTO(c);
    }

    public CustomerDTO addCustomer(CustomerDTO cdto) throws EmailNotValidException {
        Customer c = cm.toEntity(cdto);
        //Customer c = new Customer(cdto.firstName(), cdto.lastName(), cdto.email());
        c = cr.save(c);
        //return new CustomerDTO(c.getFirstName(), c.getLastName(), c.getEmail(), c.getI());
        return cm.toDTO(c);
    }

    public CustomerDTO updateCustomer(Long id, CustomerDTO cdto) throws EmailNotValidException {
        Customer c = cr.findById(id).orElseThrow(() -> new RuntimeException("Customer not Found with id" + id));
        c.setFirstName(cdto.firstName());
        c.setLastName(cdto.lastName());
        c.setEmail(cdto.email());
        cr.save(c);
        //return new CustomerDTO(c.getFirstName(), c.getLastName(), c.getEmail(), c.getI());
        return cm.toDTO(c);
    }

    public CustomerDTO deleteCustomer(Long id) {
        Customer c = cr.findById(id).orElseThrow(() -> new RuntimeException("Customer not Found with ID" + id));
        //return new CustomerDTO(c.getFirstName(), c.getLastName(), c.getEmail(), c.getI());
        return cm.toDTO(c);
    }

    public List<CustomerDTO> getCustomerByLastNameAndEmail(String lastName, String email) {
        List<Customer> cln = cr.findByLastName(lastName);
        List<Customer> ce = cr.findByEmail(email);
        cln.addAll(ce);
        //return cln.stream().map(customer -> new CustomerDTO(customer.getFirstName(), customer.getLastName(), customer.getEmail(), customer.getI())).toList();
        return cm.toDTO(cln);
    }

    public List<CustomerDTO> getCustomerByEmail(String email) {
        List<Customer> ce = cr.findByEmail(email);
        //return ce.stream().map(customer -> new CustomerDTO(customer.getFirstName(), customer.getLastName(), customer.getEmail(), customer.getI())).toList();
        return cm.toDTO(ce);
    }
}
