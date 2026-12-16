package main;



public class Calculate {
	public static void perimetr (double a, double b) {
		double perim = 2*(a+b);
		System.out.printf("%nПериметр: %nP = 2(a + b) = 2(%.2f + %.2f) = %.2f%n%n", a, b, perim);
	}
	public static void area (double a, double b) {
		double area = a*b;
		System.out.printf("%nПлощадь:  %nS = a * b = %.2f * %.2f = %.2f%n%n", a, b, area);
	}
	private static double calcDiagonal (double a, double b) {
		return Math.sqrt(a*a + b*b);
	}
	public static void diagonal (double a, double b) {
		double diagonal = calcDiagonal(a, b);
		System.out.printf("%nДиагональ: %nd = sqrt(a^2 + b^2) = sqrt(%.2f^2+%.2f^2) = %.2f%n%n", a, b, diagonal);
	}
	public static void outCircleLenght (double a, double b) {
		double diagonal = calcDiagonal(a, b);
		double outCircleLenght = 3.14*diagonal;
		System.out.printf("%nДлина описанной окружности: %nC = π * d = π * %.2f = %.2f%n%n", diagonal, outCircleLenght);
	}
	public static void inCircleRadius (double a, double b) {
		if (a==b) {
			double inCircleRadius = a/2;
			System.out.printf("%nРадиус вписанной окружности (только квадрат): %na/2 = %.2f/2 = %.2f%n%n", a, inCircleRadius);
		} else {
			System.out.println("Вписанная окружность существует только для квадрата.");
		}
	}
}
