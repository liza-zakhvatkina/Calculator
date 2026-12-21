package main;

public class TriangleCalculate {

    private static double semiPerimeter(double a, double b, double c) {
        return (a + b + c) / 2.0;
    }

    private static double areaValue(double a, double b, double c) {
        double p = semiPerimeter(a, b, c);
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    public static double perimeter(double a, double b, double c) {
        double perim = a + b + c;
        System.out.printf("%nПериметр: %nP = a + b + c = %.2f + %.2f + %.2f = %.2f%n%n", a, b, c, perim);
        return perim;
    }

    public static double area(double a, double b, double c) {
        double area = areaValue(a, b, c);
        double p = semiPerimeter(a, b, c);
        System.out.printf("%nПлощадь (Герон): %nS = sqrt(p*(p-a)*(p-b)*(p-c)) = (%.2f * (%.2f - %.2f) * (%.2f - %.2f) * (%.2f - %.2f)) = %.2f%n%n", p, p, a, p, b, p, c, area);
        return area;
    }

    public static double circumscribedRadius(double a, double b, double c) {
        double area = areaValue(a, b, c);
        double r = (a * b * c) / (4.0 * area);
        System.out.printf("%nРадиус описанной окружности: %nR = a*b*c / (4*S) = %.2f * %.2f * %.2f / 4 * %.2f = %.2f%n%n", a, b, c, area, r);
        return r;
    }

    public static double inscribedRadius(double a, double b, double c) {
        double area = areaValue(a, b, c);
        double p = semiPerimeter(a, b, c);
        double r = area / p;
        System.out.printf("%nРадиус вписанной окружности: %nr = S / p = %.2f / %.2f = %.2f%n%n", area, p, r);
        return r;
    }

    public static String type(double a, double b, double c) {
        String bySides;
        if (a == b && b == c) {
            bySides = "равносторонний";
        } else if (a == b || b == c || a == c) {
            bySides = "равнобедренный";
        } else {
            bySides = "разносторонний";
        }

        double eps = 1e-9;
        boolean right = Math.abs(a * a + b * b - c * c) < eps
                || Math.abs(a * a + c * c - b * b) < eps
                || Math.abs(b * b + c * c - a * a) < eps;

        String result = bySides + (right ? " (прямоугольный)" : "");
        System.out.printf("%nТип треугольника: %s%n%n", result);
        return result;
    }
}
