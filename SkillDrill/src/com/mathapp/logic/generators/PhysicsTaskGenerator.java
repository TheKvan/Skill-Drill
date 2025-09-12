package com.mathapp.logic.generators;

import com.mathapp.model.Task;
import com.mathapp.model.TaskDifficulty;
import com.mathapp.model.TaskTopic;
import com.mathapp.util.MathHelper;

/**
 * Генератор задач по физике
 */
public class PhysicsTaskGenerator extends TaskGenerator {

    // Константы для расчетов
    private static final double GRAVITY = 10.0; // Ускорение свободного падения, м/с²
    private static final double WATER_DENSITY = 1000.0; // Плотность воды, кг/м³
    private static final double SPECIFIC_HEAT_WATER = 4200.0; // Удельная теплоемкость воды, Дж/(кг·°C)
    private static final double SPECIFIC_HEAT_ICE = 2100.0; // Удельная теплоемкость льда, Дж/(кг·°C)
    private static final double LATENT_HEAT_FUSION = 334000.0; // Удельная теплота плавления льда, Дж/кг

    @Override
    public Task generateTask(TaskTopic topic, TaskDifficulty difficulty) {
        switch (topic) {
            case KINEMATICS:
                return generateKinematicsTask(difficulty);
            case DYNAMICS:
                return generateDynamicsTask(difficulty);
            case HYDROSTATICS:
                return generateHydrostaticsTask(difficulty);
            case THERMODYNAMICS:
                return generateThermodynamicsTask(difficulty);
            case ELECTRICITY:
                return generateElectricityTask(difficulty);
            default:
                throw new IllegalArgumentException("Неизвестная тема: " + topic);
        }
    }

    // ========== КИНЕМАТИКА ==========

    private Task generateKinematicsTask(TaskDifficulty difficulty) {
        switch (difficulty) {
            case EASY: return generateKinematicsEasy();
            case MEDIUM: return generateKinematicsMedium();
            case HARD: return generateKinematicsHard();
            default: return generateKinematicsEasy();
        }
    }

    private Task generateKinematicsEasy() {
        int speed = MathHelper.getRandomInt(2, 20);        // Скорость от 2 до 20 м/с (целое)
        int time = MathHelper.getRandomInt(5, 30);         // Время от 5 до 30 с (целое)
        int distance = speed * time;                       // S = v * t (целое)

        String question = String.format(
                "Тело движется равномерно со скоростью %d м/с. Какой путь оно пройдет за %d секунд?",
                speed, time
        );

        return new Task(question, distance, TaskDifficulty.EASY, TaskTopic.KINEMATICS);
    }

    private Task generateKinematicsMedium() {
        int acceleration = MathHelper.getRandomInt(2, 6);  // Ускорение от 2 до 6 м/с² (целое)
        int time = MathHelper.getRandomInt(4, 15);         // Время от 4 до 15 с (целое)
        int distance = (acceleration * time * time) / 2;   // S = (a * t²) / 2 (целое)

        String question = String.format(
                "Тело начинает двигаться равноускоренно из состояния покоя с ускорением %d м/с². " +
                        "Какой путь оно пройдет за %d секунд?",
                acceleration, time
        );

        return new Task(question, distance, TaskDifficulty.MEDIUM, TaskTopic.KINEMATICS);
    }

    private Task generateKinematicsHard() {
        int initialVelocity = MathHelper.getRandomInt(2, 12);  // Начальная скорость от 2 до 12 м/с (целое)
        int acceleration = MathHelper.getRandomInt(1, 5);      // Ускорение от 1 до 5 м/с² (целое)
        int time = MathHelper.getRandomInt(5, 20);             // Время от 5 до 20 с (целое)
        int distance = (initialVelocity * time) + (acceleration * time * time) / 2; // S = v0*t + (a*t²)/2 (целое)

        String question = String.format(
                "Тело движется с начальной скоростью %d м/с и ускорением %d м/с². " +
                        "Какой путь оно пройдет за %d секунд?",
                initialVelocity, acceleration, time
        );

        return new Task(question, distance, TaskDifficulty.HARD, TaskTopic.KINEMATICS);
    }

    // ========== ДИНАМИКА ==========

    private Task generateDynamicsTask(TaskDifficulty difficulty) {
        switch (difficulty) {
            case EASY: return generateDynamicsEasy();
            case MEDIUM: return generateDynamicsMedium();
            case HARD: return generateDynamicsHard();
            default: return generateDynamicsEasy();
        }
    }

    private Task generateDynamicsEasy() {
        int mass = MathHelper.getRandomInt(2, 20);         // Масса от 2 до 20 кг (целое)
        int acceleration = MathHelper.getRandomInt(1, 5);  // Ускорение от 1 до 5 м/с² (целое)
        int force = mass * acceleration;                   // F = m * a (целое)

        String question = String.format(
                "Тело массой %d кг движется с ускорением %d м/с². " +
                        "Найдите равнодействующую силу, действующую на тело.",
                mass, acceleration
        );

        return new Task(question, force, TaskDifficulty.EASY, TaskTopic.DYNAMICS);
    }

    private Task generateDynamicsMedium() {
        int mass = MathHelper.getRandomInt(5, 50);         // Масса от 5 до 50 кг (целое)
        int frictionCoefficientPercent = MathHelper.getRandomInt(10, 80); // Коэффициент трения от 0.1 до 0.8 (в процентах)
        double frictionCoefficient = frictionCoefficientPercent / 100.0; // Перевод в десятичную дробь
        int normalForce = mass * 10;                       // N = m * g, где g = 10 м/с² (целое)
        int frictionForce = (int)(frictionCoefficient * normalForce); // Fтр = μ * N (целое)

        String question = String.format(
                "Тело массой %d кг движется по горизонтальной поверхности. " +
                        "Коэффициент трения равен 0.%d. Найдите силу трения, действующую на тело.",
                mass, frictionCoefficientPercent
        );

        return new Task(question, frictionForce, TaskDifficulty.MEDIUM, TaskTopic.DYNAMICS);
    }

    private Task generateDynamicsHard() {
        int mass = MathHelper.getRandomInt(10, 100);       // Масса от 10 до 100 кг (целое)
        int angle = MathHelper.getRandomInt(20, 40);       // Угол наклона от 20 до 40 градусов (целое)
        double angleRad = Math.toRadians(angle);           // Перевод в радианы
        int gravityForce = mass * 10;                      // Fтяж = m * g, где g = 10 м/с² (целое)
        int parallelForce = (int)(gravityForce * Math.sin(angleRad)); // Fпаралл = m*g*sin(α) (целое)

        String question = String.format(
                "Тело массой %d кг находится на наклонной плоскости с углом %d°. " +
                        "Найдите составляющую силы тяжести, направленную вдоль плоскости.",
                mass, angle
        );

        return new Task(question, parallelForce, TaskDifficulty.HARD, TaskTopic.DYNAMICS);
    }

    // ========== ГИДРОСТАТИКА ==========

    private Task generateHydrostaticsTask(TaskDifficulty difficulty) {
        switch (difficulty) {
            case EASY: return generateArchimedesEasy();
            case MEDIUM: return generateArchimedesMedium();
            case HARD: return generateArchimedesHard();
            default: return generateArchimedesEasy();
        }
    }

    private Task generateArchimedesEasy() {
        int volume = MathHelper.getRandomInt(1, 20);       // Объем от 1 до 20 дм³ (целое)
        double volumeM3 = volume / 1000.0;                 // Перевод в м³
        int force = (int)(WATER_DENSITY * GRAVITY * volumeM3); // F_A = ρ * g * V (целое)

        String question = String.format(
                "В воду погружен однородный шарик объемом %d дм³. " +
                        "Найдите выталкивающую силу, действующую на него. Плотность воды 1000 кг/м³.",
                volume
        );

        return new Task(question, force, TaskDifficulty.EASY, TaskTopic.HYDROSTATICS);
    }

    private Task generateArchimedesMedium() {
        int volume = MathHelper.getRandomInt(1, 15);       // Объем от 1 до 15 дм³ (целое)
        int density = MathHelper.getRandomInt(800, 1200);  // Плотность жидкости от 800 до 1200 кг/м³ (целое)
        double volumeM3 = volume / 1000.0;                 // Перевод в м³
        int force = (int)(density * GRAVITY * volumeM3);   // F_A = ρ * g * V (целое)

        String question = String.format(
                "Тело объемом %d дм³ полностью погружено в жидкость плотностью %d кг/м³. " +
                        "Найдите выталкивающую силу, действующую на тело.",
                volume, density
        );

        return new Task(question, force, TaskDifficulty.MEDIUM, TaskTopic.HYDROSTATICS);
    }

    private Task generateArchimedesHard() {
        int height = MathHelper.getRandomInt(20, 100);     // Высота цилиндра от 20 до 100 см (целое)
        int area = MathHelper.getRandomInt(100, 1000);     // Площадь основания от 100 до 1000 см² (целое)
        int fluidDensity = MathHelper.getRandomInt(800, 1200); // Плотность жидкости (целое)
        int bodyDensity = MathHelper.getRandomInt(500, 1100);  // Плотность тела (целое)

        double heightM = height / 100.0;                   // Перевод в метры
        double areaM2 = area / 10000.0;                    // Перевод в м²
        double immersedFraction = (double) bodyDensity / fluidDensity; // h_immersed/h = ρ_body/ρ_fluid

        String question = String.format(
                "Цилиндр высотой %d см и площадью основания %d см² плавает в жидкости плотностью %d кг/м³. " +
                        "Определите, какая часть цилиндра погружена в жидкость, если его плотность равна %d кг/м³.",
                height, area, fluidDensity, bodyDensity
        );

        return new Task(question, immersedFraction, TaskDifficulty.HARD, TaskTopic.HYDROSTATICS);
    }

    // ========== ТЕПЛОВЫЕ ЯВЛЕНИЯ ==========

    private Task generateThermodynamicsTask(TaskDifficulty difficulty) {
        switch (difficulty) {
            case EASY: return generateThermodynamicsEasy();
            case MEDIUM: return generateThermodynamicsMedium();
            case HARD: return generateThermodynamicsHard();
            default: return generateThermodynamicsEasy();
        }
    }

    private Task generateThermodynamicsEasy() {
        int mass = MathHelper.getRandomInt(1, 5);          // Масса воды от 1 до 5 кг (целое)
        int deltaTemp = MathHelper.getRandomInt(10, 50);   // Изменение температуры от 10 до 50°C (целое)
        int heat = (int)(SPECIFIC_HEAT_WATER * mass * deltaTemp); // Q = c * m * ΔT (целое)

        String question = String.format(
                "Какое количество теплоты необходимо для нагрева %d кг воды на %d°C? " +
                        "Удельная теплоемкость воды 4200 Дж/(кг·°C).",
                mass, deltaTemp
        );

        return new Task(question, heat, TaskDifficulty.EASY, TaskTopic.THERMODYNAMICS);
    }

    private Task generateThermodynamicsMedium() {
        int mass = MathHelper.getRandomInt(1, 2);          // Масса льда от 1 до 2 кг (целое)
        int heat = (int)(LATENT_HEAT_FUSION * mass);       // Q = λ * m (целое)

        String question = String.format(
                "Какое количество теплоты необходимо для плавления %d кг льда, взятого при 0°C? " +
                        "Удельная теплота плавления льда 334 кДж/кг.",
                mass
        );

        return new Task(question, heat, TaskDifficulty.MEDIUM, TaskTopic.THERMODYNAMICS);
    }

    private Task generateThermodynamicsHard() {
        int mass = MathHelper.getRandomInt(1, 2);          // Масса льда от 1 до 2 кг (целое)
        int initialTemp = -MathHelper.getRandomInt(5, 20); // Начальная температура от -20 до -5°C (целое)
        int deltaTemp = -initialTemp;                      // Нагрев до 0°C (целое)

        int heat1 = (int)(SPECIFIC_HEAT_ICE * mass * deltaTemp); // Нагрев льда: Q1 = c_льда * m * ΔT
        int heat2 = (int)(LATENT_HEAT_FUSION * mass);      // Плавление: Q2 = λ * m
        int totalHeat = heat1 + heat2;                     // Общее количество теплоты (целое)

        String question = String.format(
                "Какое количество теплоты необходимо для превращения %d кг льда " +
                        "при температуре %d°C в воду при 0°C? Удельная теплоемкость льда 2100 Дж/(кг·°C), " +
                        "удельная теплота плавления 334 кДж/кг.",
                mass, initialTemp
        );

        return new Task(question, totalHeat, TaskDifficulty.HARD, TaskTopic.THERMODYNAMICS);
    }

    // ========== ЭЛЕКТРИЧЕСТВО ==========

    private Task generateElectricityTask(TaskDifficulty difficulty) {
        switch (difficulty) {
            case EASY: return generateElectricityEasy();
            case MEDIUM: return generateElectricityMedium();
            case HARD: return generateElectricityHard();
            default: return generateElectricityEasy();
        }
    }

    private Task generateElectricityEasy() {
        int voltage = MathHelper.getRandomInt(12, 220);    // Напряжение от 12 до 220 В (целое)
        int resistance = MathHelper.getRandomInt(10, 100); // Сопротивление от 10 до 100 Ом (целое)
        int current = voltage / resistance;                // I = U / R (целое)

        String question = String.format(
                "Через резистор сопротивлением %d Ом при напряжении %d В протекает электрический ток. " +
                        "Найдите силу тока.",
                resistance, voltage
        );

        return new Task(question, current, TaskDifficulty.EASY, TaskTopic.ELECTRICITY);
    }

    private Task generateElectricityMedium() {
        int voltage = MathHelper.getRandomInt(110, 380);   // Напряжение от 110 до 380 В (целое)
        int resistance = MathHelper.getRandomInt(20, 200); // Сопротивление от 20 до 200 Ом (целое)
        int power = (voltage * voltage) / resistance;      // P = U² / R (целое)

        String question = String.format(
                "Найдите мощность, потребляемую резистором сопротивлением %d Ом " +
                        "при напряжении %d В.",
                resistance, voltage
        );

        return new Task(question, power, TaskDifficulty.MEDIUM, TaskTopic.ELECTRICITY);
    }

    private Task generateElectricityHard() {
        int r1 = MathHelper.getRandomInt(10, 50);          // Сопротивление 1 от 10 до 50 Ом (целое)
        int r2 = MathHelper.getRandomInt(20, 70);          // Сопротивление 2 от 20 до 70 Ом (целое)
        int r3 = MathHelper.getRandomInt(30, 100);         // Сопротивление 3 от 30 до 100 Ом (целое)
        int totalResistance = r1 + r2 + r3;                // R_общ = R1 + R2 + R3 (целое)

        String question = String.format(
                "Три резистора сопротивлением %d Ом, %d Ом и %d Ом соединены последовательно. " +
                        "Найдите общее сопротивление цепи.",
                r1, r2, r3
        );

        return new Task(question, totalResistance, TaskDifficulty.HARD, TaskTopic.ELECTRICITY);
    }
}