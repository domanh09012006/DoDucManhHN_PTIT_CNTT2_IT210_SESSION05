package com.restaurant.bai5;

import com.restaurant.common.Dish;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class OrderRepository {
    public Dish findDishById(int id) {
        if (id == 1) return new Dish(1, "Sườn Xào Chua Ngọt", 120000, true);
        return null;
    }
}