package com.restaurant.bai2.controller;

import com.restaurant.bai2.model.Dish;
import com.restaurant.bai2.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
public class DishController {

    private final DishService dishService;

    public DishController(DishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping(value = "/dishes")
    public String showDish (Model model) {

        List<Dish> dishList = dishService.getAllDishes();

        model.addAttribute("dishes", dishList);

        return "dish-list";
    }

    @GetMapping(value = "dishes/edit/{id}")
    public String showEditForm (@PathVariable("id") int id, Model model, RedirectAttributes redirectAttributes) {
        Dish dish = dishService.getDishById(id);

        if (dish == null){
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy dish");
            return "redirect:/dishes";
        }

        model.addAttribute("dish", dish);
        return "edit-dish";
    }
}
