package com.cursodevsuperior.aulas.services;

import com.cursodevsuperior.aulas.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private Order order;
    private ShippingService shippingService;

    public OrderService(ShippingService shippingService) {
        this.shippingService = shippingService;
    }

    public double total(Order order) {
        double discount = 1 - order.getDiscount() / 100;
        double shipping = shippingService.shipping(order);
        return (order.getBasic() * discount + shipping);
    }
}
