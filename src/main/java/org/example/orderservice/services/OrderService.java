package org.example.orderservice.services;

import org.example.orderservice.entity.Order;
import org.example.orderservice.repository.OrderRepo;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class OrderService {
    private final RestTemplate restTemplate;
    private final OrderRepo orderRepo;
    public OrderService(OrderRepo orderRepo, RestTemplate restTemplate) {
        this.orderRepo = orderRepo;
        this.restTemplate = restTemplate;
    }
    public void createOrder(Order order)
    {
        getProductDetails();

        orderRepo.save(order);
    }
    public List<String> getAOrders(){
        return orderRepo.findAll().stream().map(Order::getName).toList();
    }
public String getProductDetails(){
        return restTemplate.
                getForObject("http://PRODUCTSERVICE/api/products",String.class);
}



}