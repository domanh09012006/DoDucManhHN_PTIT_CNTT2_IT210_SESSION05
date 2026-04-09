package com.restaurant.bai3;

import com.restaurant.common.Dish;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class AdminDishService {
    private List<Dish> mockData = new ArrayList<>();

    public AdminDishService() {
        mockData.add(new Dish(1, "Phở Bò", 50000, true));
        mockData.add(new Dish(2, "Bún Chả", 45000, true));
    }

    public List<Dish> getAll() { return mockData; }

    public Dish findById(int id) {
        return mockData.stream().filter(d -> d.getId() == id).findFirst().orElse(null);
    }
}