package main;

import java.util.ArrayList;
import java.util.List;

public class History {

    private static final List<String> records = new ArrayList<>();

    public static void add(String record) {
        records.add(record);
    }

    public static void printAll() {
        if (records.isEmpty()) {
            System.out.println("История пуста.");
            return;
        }
        System.out.println("История вычислений:");
        for (int i = 0; i < records.size(); i++) {
            System.out.println((i + 1) + ". " + records.get(i));
        }
    }

    public static String formatParam(double v) {
        if (v == Math.floor(v) && !Double.isInfinite(v)) {
            return String.format("%.0f", v);
        }
        return String.format("%.2f", v);
    }
}
