package com.mathapp.util;

/**
 * Вспомогательный класс для математических операций и форматирования
 */
public class MathHelper {

    /**
     * Форматирует число
     */
    public static String formatNumber(double number) {
        if (number == (int) number) {
            return String.valueOf((int) number);
        } else {
            return String.format("%.2f", number).replace(",", ".");
        }
    }

    /**
     * Генерирует случайное число
     */
    public static int getRandomInt(int min, int max) {
        return min + (int) (Math.random() * (max - min + 1));
    }

    /**
     * Генерирует случайное число float
     */
    public static double getRandomDouble(double min, double max) {
        return min + (Math.random() * (max - min));
    }
}