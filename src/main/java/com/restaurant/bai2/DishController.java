package com.restaurant.bai2;

import com.restaurant.common.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/bai2")
public class DishController {
    @GetMapping("/dishes")
    public String listDishes(Model model) {
        List<Dish> dishList = new ArrayList<>();
        dishList.add(new Dish(1, "Phở Bò Hà Nội", 55000, true));
        dishList.add(new Dish(2, "Bún Chả", 45000, false));
        dishList.add(new Dish(3, "Cơm Tấm Sườn", 60000, true));
        model.addAttribute("dishes", dishList);
        return "dish-list";
    }
}