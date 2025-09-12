package com.mathapp.panels;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;

import com.mathapp.MainFrame;

/**
 * Панель главного меню
 */
public class MainMenuPanel extends JPanel {
    private MainFrame mainFrame;
    
    public MainMenuPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        initializePanel();
    }
    
    private void initializePanel() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Заголовок
        JLabel titleLabel = new JLabel("Главное меню");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(titleLabel, gbc);
        
        // Кнопка Начать решать
        JButton startButton = new JButton("Начать решать");
        startButton.setFont(new Font("Arial", Font.PLAIN, 16));
        startButton.addActionListener(e -> navigateToSubjectSelection());
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        add(startButton, gbc);
        
        // Кнопка Успехи
        JButton progressButton = new JButton("Успехи");
        progressButton.setFont(new Font("Arial", Font.PLAIN, 16));
        progressButton.addActionListener(e -> showPlaceholder("Функционал 'Успехи' в разработке"));
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(progressButton, gbc);
        
        // Кнопка Выйти
        JButton exitButton = new JButton("Выйти");
        exitButton.setFont(new Font("Arial", Font.PLAIN, 16));
        exitButton.addActionListener(e -> navigateToLogin());
        gbc.gridx = 0;
        gbc.gridy = 3;
        add(exitButton, gbc);
    }
    
    private void navigateToSubjectSelection() {
        mainFrame.showPanel(MainFrame.SUBJECT_SELECTION_PANEL);
    }
    
    private void showPlaceholder(String message) {
        // В будущем можно передавать сообщение для placeholder
        mainFrame.showPanel(MainFrame.PLACEHOLDER_PANEL);
    }
    
    private void navigateToLogin() {
        mainFrame.showPanel(MainFrame.LOGIN_PANEL);
    }
}