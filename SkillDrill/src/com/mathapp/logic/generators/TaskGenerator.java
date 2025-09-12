package com.mathapp.logic.generators;

import com.mathapp.model.Task;
import com.mathapp.model.TaskDifficulty;
import com.mathapp.model.TaskTopic;
import java.util.Random;

/**
 * Вспомогательный класс для генерации задач
 */
public abstract class TaskGenerator {
    protected Random random;

    public TaskGenerator() {
        this.random = new Random();
    }
    public abstract Task generateTask(TaskTopic topic, TaskDifficulty difficulty);
}