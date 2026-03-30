package com.example.kafkademo;


import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.kafkademo.OrderEvent;

@Service
public class OrderConsumer {

    @KafkaListener(topics = "order-topic", groupId = "order-group")
    public void consume(OrderEvent orderEvent) {
        System.out.println("Consumed event:");
        System.out.println("Order ID   : " + orderEvent.getOrderId());
        System.out.println("Product    : " + orderEvent.getProductName());
        System.out.println("Quantity   : " + orderEvent.getQuantity());
        System.out.println("Price      : " + orderEvent.getPrice());
    }
}