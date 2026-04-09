package com.restaurant.bai5;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bai5")
public class DishDetailController {
    @Autowired
    private OrderService orderService;

    @GetMapping("/detail/{id}")
    public String viewDetail(@PathVariable int id, Model model) {
        var data = orderService.getOrderDetail(id);

        if (data == null) {
            throw new ResourceNotFoundException("Món ăn ID " + id + " không tồn tại!");
        }

        model.addAllAttributes(data);
        return "order-detail";
    }
}