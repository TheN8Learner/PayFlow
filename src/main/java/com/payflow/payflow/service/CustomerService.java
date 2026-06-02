package com.payflow.payflow.service;

import com.payflow.payflow.dtos.CustomerRequestDto;
import com.payflow.payflow.dtos.CustomerResponseDto;
import com.payflow.payflow.exceptions.CustomerNotFoundException;
import com.payflow.payflow.exceptions.OrderNotFoundException;
import com.payflow.payflow.model.Customer;
import com.payflow.payflow.repository.CustomerRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private final  CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Page<CustomerResponseDto> getCustomers(Pageable pageable){
        return customerRepository.findAll(pageable).map(
                customer -> new CustomerResponseDto(
                        customer.getId(),
                        customer.getFirstName(),
                        customer.getLastName(),
                        customer.getEmail()
                )
        );
    }

    public CustomerResponseDto createCustomer(CustomerRequestDto customerRequestDto){
        Customer customer = new Customer(customerRequestDto.getFirstName(),
                customerRequestDto.getLastName(), customerRequestDto.getEmail());
        customerRepository.save(customer);
        return new CustomerResponseDto(
                customer.getId(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getEmail()
        );
    }

    public CustomerResponseDto getCustomerByid(Long id){
        Customer customer = customerRepository.findById(id).orElseThrow(
                ()-> new CustomerNotFoundException(id)
        );
        return  new CustomerResponseDto(
                customer.getId(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getEmail()
        );
    }

    public CustomerResponseDto modifyCustomerById(Long id, CustomerRequestDto customerRequestDto){
        Customer customer = customerRepository.findById(id).orElseThrow(
                ()-> new CustomerNotFoundException(id)
        );
        customer.setFirstName(customerRequestDto.getFirstName());
        customer.setLastName(customerRequestDto.getLastName());
        customer.setEmail(customerRequestDto.getEmail());

        Customer saved = customerRepository.save(customer);
        return  new CustomerResponseDto(
                saved.getId(),
                saved.getFirstName(),
                saved.getLastName(),
                saved.getEmail()
        );
    }

    public void deleteCustomer(Long id){
        Customer customer = customerRepository.findById(id).orElseThrow(
                ()-> new CustomerNotFoundException(id)
        );
        customerRepository.deleteById(id);
    }
}
