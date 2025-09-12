package com.mathapp;

import javax.swing.SwingUtilities;

/**
 * Главный класс приложения - точка входа
 */
public class Main {
    public static void main(String[] args) {
        // Запуск в Event Dispatch Thread для потокобезопасности Swing
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}