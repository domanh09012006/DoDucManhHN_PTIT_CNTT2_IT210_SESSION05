package com.restaurant.bai5;

import com.restaurant.common.Dish;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    public Map<String, Object> getOrderDetail(int id) {
        Dish dish = orderRepository.findDishById(id);
        if (dish == null) return null;
        double vat = dish.getPrice() * 0.1;
        double total = dish.getPrice() + vat;

        Map<String, Object> result = new HashMap<>();
        result.put("dish", dish);
        result.put("vat", vat);
        result.put("total", total);
        return result;
    }
}