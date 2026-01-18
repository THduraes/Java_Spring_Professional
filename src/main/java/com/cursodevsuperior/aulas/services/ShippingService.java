package com.cursodevsuperior.aulas.services;

import com.cursodevsuperior.aulas.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {
    private Order orderBasic;


    public double shipping(Order order){
        if(order.getBasic()>=200){
            return 0;
        }
        else if (order.getBasic()<200 &&  order.getBasic()>=100){
            return 12.00;
        }
        else {
            return 20.00;
        }
    }
}
