package model;

import java.util.Scanner;

import main.Validator;

public class Rectangle {

	public static void calc(Scanner input) {
		System.out.println("---------------(=^･ω･^=)---------------");
		System.out.println("              Calculator");
		System.out.println("(=^.^=)-------------------------(=^.^=)\n");
		System.out.println("Введите длину прямоугольника:");
		double a = Validator.validParam(input);
		System.out.println("Введите ширину прямоугольника:");
		double b = Validator.validParam(input);
		System.out.println("\n--------------------------------------------\n" + "Параметры прямоугольника: a = " + a + ", b = " + b + "\n--------------------------------------------\n");	
	}
}
