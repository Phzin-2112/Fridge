package dev.Fridge.repository;

import dev.Fridge.model.Food;
import java.util.ArrayList;
import java.util.List;

public class FoodRepository {

    private final List<Food> foods = new ArrayList<>();

    public void addFood(Food food) {
        foods.add(food);
    }

    public List<Food> getAllFoods() {
        return foods;
    }

    public void deleteFoodById(int id) {
        foods.removeIf(f -> f.id() == id);
    }
}