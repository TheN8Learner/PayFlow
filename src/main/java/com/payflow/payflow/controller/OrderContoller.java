package com.payflow.payflow.controller;

import com.payflow.payflow.dtos.OrderRequestDto;
import com.payflow.payflow.dtos.OrderResponseDto;
import com.payflow.payflow.dtos.ProductResponseDto;
import com.payflow.payflow.model.Order;
import com.payflow.payflow.repository.OrderRepository;
import com.payflow.payflow.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/orders")
public class OrderContoller {
    private  final OrderService orderService;

    public OrderContoller(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public ResponseEntity<Page<OrderResponseDto>> getAllOrders(
            @RequestParam(defaultValue =  "0") int page,
            @RequestParam(defaultValue = "10") int size
    ){
        Pageable pageable = PageRequest.of(page, size);
        Page<OrderResponseDto> orders = orderService.getAllOrders(pageable);
        return ResponseEntity.ok(orders);
    }

    @PostMapping
    public ResponseEntity<OrderResponseDto> createOrder(@Valid @RequestBody OrderRequestDto orderRequestDto){
        OrderResponseDto orderResponseDto = orderService.createOrder(orderRequestDto);
        return ResponseEntity.status(201).body(orderResponseDto);
    }

    @PutMapping("/{id}")
    public  ResponseEntity<OrderResponseDto> modifyOrder(@PathVariable  Long id,@Valid @RequestBody OrderRequestDto orderRequestDto){
        OrderResponseDto orderResponseDto = orderService.modifyOrder(id, orderRequestDto);
        return ResponseEntity.ok(orderResponseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<OrderResponseDto> deleteOrder(@PathVariable  Long id){
        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public  ResponseEntity<OrderResponseDto> getOrder(@PathVariable Long id ){
        OrderResponseDto orderResponseDto = orderService.getOrder(id);
        return  ResponseEntity.ok(orderResponseDto);
    }

    @GetMapping("/{id}/cancel")
    public ResponseEntity<Optional<OrderResponseDto>> cancelOrder(@PathVariable long id){
        Optional<OrderResponseDto> order = orderService.cancelOrder(id);
        if(order.isEmpty()){
            return  ResponseEntity.noContent().build();
        }
        return  ResponseEntity.ok(order);
    }

    @GetMapping("/{id}/pay")
    public ResponseEntity<Optional<OrderResponseDto>> payOrder(@PathVariable long id){
        Optional<OrderResponseDto> order = orderService.payOrder(id);
        if(order.isEmpty()){
            return  ResponseEntity.noContent().build();
        }
        return  ResponseEntity.ok(order);
    }

    @GetMapping("/{id}/products")
    public  ResponseEntity<List<ProductResponseDto>> getOrderProducts(@PathVariable Long id){
        List<ProductResponseDto> products = orderService.getOrderProducts(id);
        return ResponseEntity.ok(products);
    }
}
