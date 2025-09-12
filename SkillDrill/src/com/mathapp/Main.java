package com.mathapp;

import com.mathapp.logic.generators.PhysicsTaskGenerator;
import com.mathapp.model.Task;
import com.mathapp.model.TaskDifficulty;
import com.mathapp.model.TaskTopic;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {

        // Запуск GUI
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}