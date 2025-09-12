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
 * Панель выбора предмета
 */
public class SubjectSelectionPanel extends JPanel {
    private MainFrame mainFrame;
    
    public SubjectSelectionPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        initializePanel();
    }
    
    private void initializePanel() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Заголовок
        JLabel titleLabel = new JLabel("Выберите предмет");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        add(titleLabel, gbc);
        
        // Кнопка Физика
        JButton physicsButton = new JButton("Физика");
        physicsButton.setFont(new Font("Arial", Font.PLAIN, 16));
        physicsButton.addActionListener(e -> showPlaceholder("Физика"));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        add(physicsButton, gbc);
        
        // Кнопка Алгебра
        JButton algebraButton = new JButton("Алгебра");
        algebraButton.setFont(new Font("Arial", Font.PLAIN, 16));
        algebraButton.addActionListener(e -> showPlaceholder("Алгебра"));
        gbc.gridx = 1;
        gbc.gridy = 1;
        add(algebraButton, gbc);
        
        // Кнопка Геометрия
        JButton geometryButton = new JButton("Геометрия");
        geometryButton.setFont(new Font("Arial", Font.PLAIN, 16));
        geometryButton.addActionListener(e -> showPlaceholder("Геометрия"));
        gbc.gridx = 2;
        gbc.gridy = 1;
        add(geometryButton, gbc);
        
        // Кнопка Назад
        JButton backButton = new JButton("Назад в главное меню");
        backButton.setFont(new Font("Arial", Font.PLAIN, 14));
        backButton.addActionListener(e -> navigateToMainMenu());
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 3;
        add(backButton, gbc);
    }
    
    private void showPlaceholder(String subject) {
        mainFrame.showPanel(MainFrame.PLACEHOLDER_PANEL);
    }
    
    private void navigateToMainMenu() {
        mainFrame.showPanel(MainFrame.MAIN_MENU_PANEL);
    }
}