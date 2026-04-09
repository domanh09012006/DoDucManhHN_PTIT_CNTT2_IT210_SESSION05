package com.restaurant.bai3;

import com.restaurant.common.Dish;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bai3")
public class AdminDishController {

    @Autowired
    private AdminDishService dishService;
    @GetMapping("/dishes")
    public String list(Model model) {
        model.addAttribute("dishes", dishService.getAll());
        return "dish-list-admin";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable int id, Model model) {
        Dish dish = dishService.findById(id);

        if (dish == null) {
            model.addAttribute("error", "Không tìm thấy món ăn yêu cầu!");
            model.addAttribute("dishes", dishService.getAll());
            return "dish-list-admin";
        }

        model.addAttribute("dish", dish);
        return "edit-dish";
    }
}