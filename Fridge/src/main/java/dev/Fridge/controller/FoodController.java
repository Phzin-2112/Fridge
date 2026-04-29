package dev.Fridge.controller;

import dev.Fridge.model.Food;
import dev.Fridge.repository.FoodRepository;

public class FoodController {

    private final FoodRepository repository = new FoodRepository();

    public void addFood(Food food) {
        repository.addFood(food);
        System.out.println("Comida adicionada!");
    }

    public void deleteFood(int id) {
        repository.deleteFoodById(id);
        System.out.println("Comida removida!");
    }

    public void listarComidas() {
        for (Food f : repository.getAllFoods()) {
            System.out.println("ID: " + f.id());
            System.out.println("Nome: " + f.name());
            System.out.println("Categoria: " + f.category());
            System.out.println("Preço: " + f.price());
            System.out.println("-------------------");
        }
    }
}