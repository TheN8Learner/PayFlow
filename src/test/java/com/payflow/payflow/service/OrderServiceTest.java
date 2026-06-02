//package com.payflow.payflow.service;
//
//
//import com.payflow.payflow.dtos.OrderRequestDto;
//import com.payflow.payflow.dtos.OrderResponseDto;
//import com.payflow.payflow.model.Customer;
//import com.payflow.payflow.model.Order;
//import com.payflow.payflow.repository.CustomerRepository;
//import com.payflow.payflow.repository.OrderRepository;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//
//import java.util.Optional;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.when;
//
//@ExtendWith(MockitoExtension.class)
//public class OrderServiceTest {
//
//    @Mock
//    private  OrderRepository orderRepository;
//
//    @Mock
//    private CustomerRepository customerRepository;
//
//    @InjectMocks
//    private OrderService orderService;
//
//
//    @Test
//    public void shouldCreateOrder(){
//        Customer customer = new Customer("Sow", "Ibrax", "Ibrax@gmail.com");
//        customer.setId(1L);
//        Order order = new Order(50000.0, 1L);
//        order.setId(1L);
//        order.setCustomer(customer);
//
//        OrderRequestDto orderRequestDto = new OrderRequestDto(50000.0, 1L);
//
//        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
//        when(orderRepository.save(any(Order.class))).thenReturn(order);
//
//        OrderResponseDto responseDto = orderService.createOrder(orderRequestDto);
//
//        assertEquals(50000, responseDto.getTotalAMount());
//        assertEquals(1L, responseDto.getId());
//        assertEquals(1L, responseDto.getCustomerId());
//    }
//
//    @Test
//    public void shouldGetId(){
//        Customer customer = new Customer("Ali", "Sow", "Ali@gmail.com");
//        customer.setId(1L);
//        Order savedorder = new Order(5000.0, 1L);
//        savedorder.setId(1L);
//        savedorder.setCustomer(customer);
//
//        when(orderRepository.findById(1L)).thenReturn(Optional.of(savedorder));
//
//        OrderResponseDto responseDto = orderService.getOrder(1L);
//
//        assertEquals(1L, responseDto.getId());
//        assertEquals(5000.0, responseDto.getTotalAMount());
//        assertEquals(1L, responseDto.getCustomerId());
//    }
//
//    @Test
//    public void shouldModifyOrder(){
//        Customer customer = new Customer("Ali", "Sow", "Ali@gmail.com");
//        customer.setId(1L);
//        Order savedorder = new Order(5000.0, 1L);
//        savedorder.setId(1L);
//        savedorder.setCustomer(customer);
//
//        OrderRequestDto orderRequestDto = new OrderRequestDto(10000.0, 1L);
//
//        when(orderRepository.findById(1L)).thenReturn(Optional.of(savedorder));
//        when(orderRepository.save(any(Order.class))).thenReturn(savedorder);
//
//        OrderResponseDto responseDto = orderService.modifyOrder(1L, orderRequestDto);
//
//        assertEquals(10000.0, responseDto.getTotalAMount());
//    }
//
//    @Test
//    public void shouldPayOrder(){
//        Customer customer = new Customer("Ali", "Sow", "Ali@gmail.com");
//        customer.setId(1L);
//        Order savedorder = new Order(5000.0, 1L);
//        savedorder.setId(1L);
//        savedorder.setCustomer(customer);
//
//        Order neworder = new Order(savedorder.getTotalAmount(), savedorder.getCustomer().getId());
//        neworder.setCustomer(customer);
//        neworder.setStatus("PAID");
//
//        when(orderRepository.findById(1L)).thenReturn(Optional.of(savedorder));
//        when(orderRepository.save(any(Order.class))).thenReturn(neworder);
//
//        Optional<OrderResponseDto> responseDto = orderService.payOrder(1L);
//
//        assertEquals("PAID", responseDto.get().getStatus());
//    }
//
//    @Test
//    public void shouldCancelOrder(){
//        Customer customer = new Customer("Ali", "Sow", "Ali@gmail.com");
//        customer.setId(1L);
//        Order savedorder = new Order(5000.0, 1L);
//        savedorder.setId(1L);
//        savedorder.setCustomer(customer);
//
//        Order neworder = new Order(savedorder.getTotalAmount(), savedorder.getCustomer().getId());
//        neworder.setCustomer(customer);
//        neworder.setStatus("CANCELED");
//
//        when(orderRepository.findById(1L)).thenReturn(Optional.of(savedorder));
//        when(orderRepository.save(any(Order.class))).thenReturn(neworder);
//
//        Optional<OrderResponseDto> responseDto = orderService.cancelOrder(1L);
//
//        assertEquals("CANCELED", responseDto.get().getStatus());
//    }
//
//}
//
//
