package com.payflow.payflow.service;

import com.payflow.payflow.dtos.OrderRequestDto;
import com.payflow.payflow.dtos.OrderResponseDto;
import com.payflow.payflow.dtos.ProductResponseDto;
import com.payflow.payflow.exceptions.CustomerNotFoundException;
import com.payflow.payflow.exceptions.OrderNotFoundException;
import com.payflow.payflow.model.Customer;
import com.payflow.payflow.model.Order;
import com.payflow.payflow.model.Product;
import com.payflow.payflow.repository.CustomerRepository;
import com.payflow.payflow.repository.OrderRepository;
import com.payflow.payflow.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class OrderService {
    
    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;


    public OrderService(OrderRepository orderRepository, CustomerRepository customerRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
    }
    
    public Page<OrderResponseDto> getAllOrders(Pageable pageable){
        return orderRepository.findAll(pageable).map(
                order -> new OrderResponseDto(
                        order.getId(),
                        order.getTotalAmount(),
                        order.getCustomer().getId(),
                        order.getStatus()
                )
        );
    }

    public OrderResponseDto createOrder(OrderRequestDto requestDto) {
        double totalAmount = 0.0;

        Customer customer = customerRepository.findById(requestDto.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException(requestDto.getCustomerId()));

        List<Product> products = productRepository.findAllById(requestDto.getProductList());
        for(Product product:products){
            totalAmount += product.getPrice();
        }

        Order order = new Order(totalAmount, requestDto.getCustomerId(), requestDto.getProductList());
        order.setCustomer(customer);
        order.setProductList(products);

        Order saved = orderRepository.save(order);


        return new OrderResponseDto(
                saved.getId(), saved.getTotalAmount(), saved.getCustomer().getId(), saved.getStatus());
    }

    public OrderResponseDto getOrder(Long id){
        Order order = orderRepository.findById(id).orElseThrow(
                ()-> new OrderNotFoundException(id)
        );
        return new OrderResponseDto(
                order.getId(), order.getTotalAmount(), order.getCustomer().getId(), order.getStatus());
    }

    public OrderResponseDto modifyOrder(Long id, OrderRequestDto orderRequestDto){
        double totalAmount = 0;
        Order order = orderRepository.findById(id).orElseThrow(
                ()-> new OrderNotFoundException(id)
        );

        List<Product> products = productRepository.findAllById(orderRequestDto.getProductList());

        for(Product product: products){
            totalAmount += product.getPrice();
        }
        order.setTotalAmount(totalAmount);
        Order saved  = orderRepository.save(order);
        return new OrderResponseDto(
                saved.getId(), saved.getTotalAmount(), saved.getCustomer().getId(), saved.getStatus());
    }

    public void deleteOrder(Long id){
        Order order = orderRepository.findById(id).orElseThrow(
                ()-> new OrderNotFoundException(id)
        );
        orderRepository.deleteById(id);
    }

    public Optional<OrderResponseDto> payOrder(Long id){
        Order saved = new Order();
        Order order = orderRepository.findById(id).orElseThrow(
                ()-> new OrderNotFoundException(id)
        );
        if(Objects.equals(order.getStatus(), "PENDING")){
            order.setStatus("PAID");
            saved = orderRepository.save(order);
        }
        return Optional.of(new OrderResponseDto(
                saved.getId(),
                saved.getTotalAmount(),
                saved.getCustomer().getId(),
                saved.getStatus()
        ));
    }

    public Optional<OrderResponseDto> cancelOrder(Long id){
        Order saved = new Order();
        Order order = orderRepository.findById(id).orElseThrow(
                ()-> new OrderNotFoundException(id)
        );
        if(Objects.equals(order.getStatus(), "PENDING")){
            order.setStatus("CANCELED");
            saved = orderRepository.save(order);
        }
        return Optional.of(new OrderResponseDto(
                saved.getId(),
                saved.getTotalAmount(),
                saved.getCustomer().getId(),
                saved.getStatus()
        ));
    }

    public List<ProductResponseDto> getOrderProducts(Long id){
        Order order = orderRepository.findById(id).orElseThrow(
                ()-> new OrderNotFoundException(id)
        );
        List<Product> products = order.getProductList();
        List<ProductResponseDto> productResponseDtoos = new ArrayList<>();
        for(Product product: products){
            productResponseDtoos.add(
                    new ProductResponseDto(
                            product.getId(),
                            product.getName(),
                            product.getPrice(),
                            product.getDevise(),
                            product.isAvailable()
                    )
            );
        }
        return  productResponseDtoos;
    }
}
