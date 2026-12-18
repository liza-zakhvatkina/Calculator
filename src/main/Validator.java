package main;

import java.util.Scanner;

public class Validator {
	
	public static double validParam(Scanner input) {
		while (true) {
			String inputText = input.nextLine().strip().replace(",", ".");
			
			try {
				double alter = Double.parseDouble(inputText);
				if (alter > 0) {
					return alter;
				} else {
					System.out.println("Ошибка: значение должно быть > 0. Повторите ввод.");
				}
			} catch(NumberFormatException e) {
				System.out.println("Ошибка: нужно число (например 10 или 3.5). Повторите ввод.");
			}
			
		}

    }
	
	public static int validInt(Scanner input) {
        return validInt(input, 1, 8);
	}
	
	public static int validInt(Scanner input, int min, int max) {
	    while (true) {
	        String inputText = input.nextLine().trim();
	        try {
	        	 int value = Integer.parseInt(inputText);
	             if (value >= min && value <= max) {
	                 return value;
	             }
	        } catch (NumberFormatException e) {
	        
	        }
	        System.out.print("Ошибка: неизвестный пункт меню (\"" + inputText + "\")."
	                + "Повторите ввод: ");
	    }
	}
}
