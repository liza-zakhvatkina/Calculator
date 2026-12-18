package model;

import java.util.Scanner;

import main.Calculate;

import main.Validator;

public class Rectangle {

	private static void menu() {
		System.out.println("Выберите действие:");
		System.out.println("1) Периметр P = 2(a + b)");
		System.out.println("2) Площадь  S = a * b");
		System.out.println("3) Диагональ d = sqrt(a^2 + b^2)");
		System.out.println("4) Длина описанной окружности C = π * d");
		System.out.println("5) Радиус вписанной окружности (только квадрат)");
		System.out.println("6) Ввести новые параметры");
		System.out.println("7) Назад в меню выбора фигуры");
		System.out.println("8) Выход");
		System.out.println();
		System.out.print("Ваш выбор: ");
	}
	
	public static void calc(Scanner input) {
		System.out.println("---------------(=^･ω･^=)---------------");
		System.out.println("              Rectangle");
		System.out.println("(=^.^=)-------------------------(=^.^=)\n");
		System.out.println("Введите длину прямоугольника:");
		double a = Validator.validParam(input);
		System.out.println("Введите ширину прямоугольника:");
		double b = Validator.validParam(input);
		System.out.println("\n--------------------------------------------\n" + "Параметры прямоугольника: a = " + a + ", b = " + b + "\n--------------------------------------------\n");	

		while (true) {
		    menu();

		    int choice = Validator.validInt(input);

		    switch (choice) {
		        case 1 -> {
		            Calculate.perimeter(a, b);
		        }
		        case 2 -> {
		            Calculate.area(a, b);
		        }
		        case 3 -> {
		            Calculate.diagonal(a, b);
		        }
		        case 4 -> {
		            Calculate.outCircleLengh(a, b);
		        }
		        case 5 -> {
		            Calculate.inCircleRadius(a, b);
		        }
		        case 6 -> {
		            System.out.println("Введите длину прямоугольника:");
		            a = Validator.validParam(input);
		            System.out.println("Введите ширину прямоугольника:");
		            b = Validator.validParam(input);
		            System.out.println("\n----------------------------------------\n"
		                    + "Параметры прямоугольника: a = " + a + ", b = " + b
		                    + "\n----------------------------------------");
		        }
		        case 7 -> {
		            System.out.println("Возврат в меню выбора фигуры...");
		            return;
		        }
		        case 8 -> {
		        	System.out.println("Выход из программы...");
		            System.exit(0);
		        }
		        default -> {
		            System.out.println("Ошибка: неизвестный пункт меню (" + choice + ").\n"
		                    + "Повторите ввод.");
		        }
		    }

		    stop(input);
		}
	}
	
	private static void stop (Scanner input) {
		System.out.println("Нажмите Enter, чтобы продолжить...");
		input.nextLine();
	}
}
