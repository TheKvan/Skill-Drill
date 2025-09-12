package com.mathapp.panels;

import com.mathapp.MainFrame;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Панель-заглушка для функционала в разработке
 */
public class PlaceholderPanel extends JPanel {
    private MainFrame mainFrame;
    
    public PlaceholderPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        initializePanel();
    }
    
    private void initializePanel() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Заголовок
        JLabel titleLabel = new JLabel("Функционал в разработке");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(titleLabel, gbc);
        
        // Кнопка Назад
        JButton backButton = new JButton("Назад в главное меню");
        backButton.setFont(new Font("Arial", Font.PLAIN, 16));
        backButton.addActionListener(e -> navigateToMainMenu());
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(backButton, gbc);
    }
    
    private void navigateToMainMenu() {
        mainFrame.showPanel(MainFrame.MAIN_MENU_PANEL);
    }
}