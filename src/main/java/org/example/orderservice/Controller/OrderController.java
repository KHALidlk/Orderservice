package org.example.orderservice.Controller;

import org.example.orderservice.services.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class OrderController {
    private final OrderService orderService;
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }
    @GetMapping("/orders")
    public List<String> getAllOrders(){
  return   orderService.getAOrders();
    }
    @GetMapping("/products")
    public String getProductDetails(){
        return orderService.getProductDetails();
    }
}




