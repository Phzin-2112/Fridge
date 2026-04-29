package dev.Fridge;

import dev.Fridge.controller.FoodController;
import dev.Fridge.model.Food;

import java.util.Scanner;

import static java.lang.System.out;

public class FridgeApplication {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		FoodController controller = new FoodController();

		while (true) {

			out.println("\n--- Bem vindo ao freezer ---");
			out.println("1 - Adicionar comida");
			out.println("2 - Deletar comida");
			out.println("3 - Mostrar freezer");
			out.println("0 - Sair");

			out.print("Escolha: ");
			String option = scanner.nextLine();

			if (option.equals("1")) {

				out.print("ID: ");
				int id = Integer.parseInt(scanner.nextLine());

				out.print("Nome: ");
				String name = scanner.nextLine();

				out.print("Categoria: ");
				String category = scanner.nextLine();

				out.print("Preço: ");
				int price = Integer.parseInt(scanner.nextLine());

				Food food = new Food(id, name, category, price);
				controller.addFood(food);

			} else if (option.equals("2")) {

				out.print("Digite o ID: ");
				int id = Integer.parseInt(scanner.nextLine());

				controller.deleteFood(id);

			} else if (option.equals("3")) {
				out.println("\n\n");
				controller.listarComidas();

			} else if (option.equals("0")) {

				break;

			} else {
				out.println("Opção inválida!");
			}
		}

		scanner.close();
	}
}