package com.mathapp.model;

/**
 * Темы
 */
public enum TaskTopic {
    KINEMATICS("Кинематика"),
    DYNAMICS("Динамика"),
    HYDROSTATICS("Гидростатика"),
    THERMODYNAMICS("Тепловые явления"),
    ELECTRICITY("Электричество");

    private final String displayName;

    TaskTopic(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}