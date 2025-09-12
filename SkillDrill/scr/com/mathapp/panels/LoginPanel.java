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
 * Панель входа/регистрации
 */
public class LoginPanel extends JPanel {
    private MainFrame mainFrame;
    
    public LoginPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        initializePanel();
    }
    
    private void initializePanel() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Заголовок
        JLabel titleLabel = new JLabel("Добро пожаловать");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(titleLabel, gbc);
        
        // Кнопка Войти
        JButton loginButton = new JButton("Войти");
        loginButton.setFont(new Font("Arial", Font.PLAIN, 16));
        loginButton.addActionListener(e -> navigateToMainMenu());
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        add(loginButton, gbc);
        
        // Кнопка Зарегистрироваться
        JButton registerButton = new JButton("Зарегистрироваться");
        registerButton.setFont(new Font("Arial", Font.PLAIN, 16));
        registerButton.addActionListener(e -> navigateToMainMenu());
        gbc.gridx = 1;
        gbc.gridy = 1;
        add(registerButton, gbc);
    }
    
    private void navigateToMainMenu() {
        mainFrame.showPanel(MainFrame.MAIN_MENU_PANEL);
    }
}