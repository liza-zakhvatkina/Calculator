package model;

import java.util.Scanner;
import main.History;
import main.Validator;
import main.TriangleCalculate;

public class Triangle {

    private static void menu() {
        System.out.println("Выберите действие:");
        System.out.println("1) Периметр P = a + b + c");
        System.out.println("2) Площадь S (формула Герона)");
        System.out.println("3) Тип треугольника (и проверка на прямоугольный)");
        System.out.println("4) Радиус описанной окружности R = a*b*c / (4*S)");
        System.out.println("5) Радиус вписанной окружности r = S / p");
        System.out.println("6) Ввести новые параметры");
        System.out.println("7) Назад в меню выбора фигуры");
        System.out.println("8) Выход");
        System.out.println();
        System.out.print("Ваш выбор: ");
    }

    private static double[] readSides(Scanner input) {
        while (true) {
            System.out.println("Введите сторону a:");
            double a = Validator.validParam(input);
            System.out.println("Введите сторону b:");
            double b = Validator.validParam(input);
            System.out.println("Введите сторону c:");
            double c = Validator.validParam(input);

            if (a + b > c && a + c > b && b + c > a) {
                return new double[]{a, b, c};
            } else {
                System.out.println("Ошибка: треугольника с такими сторонами не существует. "
                        + "Сумма любых двух сторон должна быть больше третьей. Повторите ввод.\n");
            }
        }
    }

    private static String histParams(double a, double b, double c) {
        return History.formatParam(a) + "×" + History.formatParam(b) + "×" + History.formatParam(c);
    }

    public static void calc(Scanner input) {
        System.out.println("--------------(=^･ω･^=)=-------------");
        System.out.println("              Triangle");
        System.out.println("(=^.^=)-----------------------(=^.^=)\n");

        double[] sides = readSides(input);
        double a = sides[0], b = sides[1], c = sides[2];

        System.out.println("\n--------------------------------------------------\n"
                + "Параметры треугольника: a = " + a + ", b = " + b + ", c = " + c
                + "\n--------------------------------------------------\n");

        while (true) {
            menu();

            int choice = Validator.validInt(input);

            switch (choice) {
                case 1 -> {
                    double p = TriangleCalculate.perimeter(a, b, c);
                    History.add("Треугольник (" + histParams(a, b, c) + "): Периметр = " + String.format("%.2f", p));
                }
                case 2 -> {
                    double s = TriangleCalculate.area(a, b, c);
                    History.add("Треугольник (" + histParams(a, b, c) + "): Площадь = " + String.format("%.2f", s));
                }
                case 3 -> {
                    String t = TriangleCalculate.type(a, b, c);
                    History.add("Треугольник (" + histParams(a, b, c) + "): Тип = " + t);
                }
                case 4 -> {
                    double r = TriangleCalculate.circumscribedRadius(a, b, c);
                    History.add("Треугольник (" + histParams(a, b, c) + "): Радиус описанной окружности = " + String.format("%.2f", r));
                }
                case 5 -> {
                    double r = TriangleCalculate.inscribedRadius(a, b, c);
                    History.add("Треугольник (" + histParams(a, b, c) + "): Радиус вписанной окружности = " + String.format("%.2f", r));
                }
                case 6 -> {
                    sides = readSides(input);
                    a = sides[0];
                    b = sides[1];
                    c = sides[2];
                    System.out.println("\n--------------------------------------------------\n"
                            + "Параметры треугольника: a = " + a + ", b = " + b + ", c = " + c
                            + "\n--------------------------------------------------\n");
                }
                case 7 -> {
                    System.out.println("Возврат в меню выбора фигуры...");
                    return;
                }
                case 8 -> {
                    System.out.println("Выход из программы...");
                    System.exit(0);
                }
            }
            stop(input);
        }
    }

    private static void stop(Scanner input) {
        System.out.println("Нажмите Enter, чтобы продолжить...");
        input.nextLine();
    }
}
