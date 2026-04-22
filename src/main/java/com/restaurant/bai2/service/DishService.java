package com.restaurant.bai2.service;
import com.restaurant.bai2.model.Dish;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DishService {
    public List<Dish> getAllDishes() {
        List<Dish> dishList = new ArrayList<>();
        dishList.add(new Dish(1, "Phở Bò Kobe", 95000.0, true));
        dishList.add(new Dish(2, "Bún Chả Hà Nội", 50000.0, true));
        dishList.add(new Dish(3, "Cơm Tấm Sườn Bì", 45000.0, false)); // Hết hàng
        dishList.add(new Dish(4, "Gỏi Cuốn Tôm Thịt", 35000.0, true));
        dishList.add(new Dish(5, "Bánh Mì Huỳnh Hoa", 65000.0, true));

        return dishList;
    }

    public Dish getDishById (int id) {
        for (Dish dish : getAllDishes()) {
            if (dish.getId() == id){
                return dish;
            }
        }
        return null;
    }
}
