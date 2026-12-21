package main;

public class Calculate {
    public static double perimeter(double a, double b) {
        double perim = 2 * (a + b);
        System.out.printf("%nПериметр: %nP = 2(a + b) = 2(%.2f + %.2f) = %.2f%n%n", a, b, perim);
        return perim;
    }
    public static double area(double a, double b) {
        double area = a * b;
        System.out.printf("%nПлощадь:  %nS = a * b = %.2f * %.2f = %.2f%n%n", a, b, area);
        return area;
    }
    private static double calcDiagonal(double a, double b) {
        return Math.sqrt(a * a + b * b);
    }
    public static double diagonal(double a, double b) {
        double diagonal = calcDiagonal(a, b);
        System.out.printf("%nДиагональ: %nd = sqrt(a^2 + b^2) = sqrt(%.2f^2+%.2f^2) = %.2f%n%n", a, b, diagonal);
        return diagonal;
    }
    public static double outCircleLengh(double a, double b) {
        double diagonal = calcDiagonal(a, b);
        double outCircleLenght = Math.PI * diagonal;
        System.out.printf("%nДлина описанной окружности: %nC = π * d = π * %.2f = %.2f%n%n", diagonal, outCircleLenght);
        return outCircleLenght;
    }
    public static Double inCircleRadius(double a, double b) {
        final double EPS = 1e-9;
        if (Math.abs(a - b) < EPS) {
            double inCircleRadius = a / 2;
            System.out.printf("%nРадиус вписанной окружности (только квадрат): %na/2 = %.2f/2 = %.2f%n%n", a, inCircleRadius);
            return inCircleRadius;
        } else {
            System.out.println("Вписанная окружность существует только для квадрата.");
            return null;
        }
    }
}
