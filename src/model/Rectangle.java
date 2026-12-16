package model;

import java.util.Scanner;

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
		System.out.println("7) Выход");
		System.out.println();
		System.out.print("Ваш выбор: ");
	}
	
	public static void calc(Scanner input) {
		System.out.println("---------------(=^･ω･^=)---------------");
		System.out.println("              Calculator");
		System.out.println("(=^.^=)-------------------------(=^.^=)\n");
		System.out.println("Введите длину прямоугольника:");
		double a = Validator.validParam(input);
		System.out.println("Введите ширину прямоугольника:");
		double b = Validator.validParam(input);
		System.out.println("\n--------------------------------------------\n" + "Параметры прямоугольника: a = " + a + ", b = " + b + "\n--------------------------------------------\n");	

		while(true) {
	    	menu();
	    	int choice = input.nextInt();
	    	input.nextLine();

	    }
	}
}
