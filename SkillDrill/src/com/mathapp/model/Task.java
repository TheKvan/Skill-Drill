package com.mathapp.model;

/**
 * Вывод задачи и ответа
 */
public class Task {
    private final String question;
    private final double answer;
    private final TaskDifficulty difficulty;
    private final TaskTopic topic;

    public Task(String question, double answer, TaskDifficulty difficulty, TaskTopic topic) {
        this.question = question;
        this.answer = answer;
        this.difficulty = difficulty;
        this.topic = topic;
    }

    public String getQuestion() {
        return question;
    }

    public double getAnswer() {
        return answer;
    }

    public TaskDifficulty getDifficulty() {
        return difficulty;
    }

    public TaskTopic getTopic() {
        return topic;
    }

    @Override
    public String toString() {
        return String.format("[%s - %s] %s\nОтвет: %.2f",
                topic.getDisplayName(), difficulty.getDisplayName(), question, answer);
    }
}