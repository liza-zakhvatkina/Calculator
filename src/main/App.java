package main;

import java.util.Scanner;
import model.Rectangle;
import model.Triangle;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("---------------(=^･ω･^=)---------------");
            System.out.println("              Calculator");
            System.out.println("(=^.^=)-------------------------(=^.^=)\n");
            System.out.println("Выберите фигуру:");
            System.out.println("1) Прямоугольник");
            System.out.println("2) Треугольник");
            System.out.println("3) История");
            System.out.println("0) Выход");
            System.out.print("Ваш выбор: ");

            int choice = Validator.validInt(input, 0, 3);

            switch (choice) {
                case 1 -> Rectangle.calc(input);
                case 2 -> Triangle.calc(input);
                case 3 -> {
                    History.printAll();
                    stop(input);
                }
                case 0 -> {
                    System.out.println("Выход из программы...");
                    return;
                }
            }
        }
    }

    private static void stop(Scanner input) {
        System.out.println("Нажмите Enter, чтобы продолжить...");
        input.nextLine();
    }
}
