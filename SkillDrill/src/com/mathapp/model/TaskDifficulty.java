package com.mathapp.model;

/**
 * Уровни сложности
 */
public enum TaskDifficulty {
    EASY("Легкий"),
    MEDIUM("Средний"),
    HARD("Сложный");

    private final String displayName;

    TaskDifficulty(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}