package com.example.demo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Order;
import com.example.demo.services.OrderService;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private static final Logger logger = LoggerFactory.getLogger(OrderController.class);

    private OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Equivalent: @GetMapping
    @RequestMapping(value = "", method = RequestMethod.GET)
    public List<Order> getAllOrders() {
        logger.info("Fetching all orders");
        List<Order> orders = orderService.getAllOrders();
        logger.debug("Found {} orders", orders.size());
        return orders;
    }

    // Equivalent: @GetMapping("/{id}")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public Order getOrderById(@PathVariable Integer id) {
        logger.info("Fetching order with id: {}", id);
        Order order = orderService.getOrderById(id);
        if (order != null) {
            logger.debug("Order details: {}", order);
        } else {
            logger.warn("Order with id {} not found", id);
        }
        return order;
    }

    // Equivalent: @PostMapping
    @RequestMapping(value = "", method = RequestMethod.POST)
    public Order createOrder(@RequestBody Order order) {
        logger.info("Creating new order: {}", order);
        Order saved = orderService.saveOrder(order);
        logger.debug("Created order with id: {}", saved.getId());
        return saved;
    }

    // Equivalent: @DeleteMapping("/{id}")
    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public void deleteOrder(@PathVariable Integer id) {
        logger.info("Deleting order with id: {}", id);
        orderService.deleteOrder(id);
        logger.debug("Deleted order with id: {}", id);
    }
}
