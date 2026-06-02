package com.payflow.payflow.controller;


import com.payflow.payflow.dtos.CustomerRequestDto;
import com.payflow.payflow.dtos.CustomerResponseDto;
import com.payflow.payflow.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private  final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    public ResponseEntity<Page<CustomerResponseDto>> getCustomers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ){
        Pageable pageable = PageRequest.of(page, size);
        Page<CustomerResponseDto> customer = customerService.getCustomers(pageable);
        return ResponseEntity.ok(customer);
    }

    @PostMapping
    public ResponseEntity<CustomerResponseDto> createCustomer(@Valid @RequestBody CustomerRequestDto customerRequestDto){
        CustomerResponseDto customerResponseDto = customerService.createCustomer(customerRequestDto);
        return ResponseEntity.status(201).body(customerResponseDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponseDto> getCustomer(@PathVariable Long id){
        CustomerResponseDto customerResponseDto = customerService.getCustomerByid(id);
        return ResponseEntity.ok(customerResponseDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponseDto> modifyCustomer(@PathVariable Long id,@Valid @RequestBody CustomerRequestDto customerRequestDto){
        CustomerResponseDto customerResponseDto = customerService.modifyCustomerById(id, customerRequestDto);
        return ResponseEntity.ok(customerResponseDto);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<CustomerResponseDto> deleteCustomer(@PathVariable Long id){
        customerService.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }

}
