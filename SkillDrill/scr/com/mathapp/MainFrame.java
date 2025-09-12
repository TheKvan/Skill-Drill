package com.mathapp;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.CardLayout;
import java.awt.Dimension;

import com.mathapp.panels.LoginPanel;
import com.mathapp.panels.MainMenuPanel;
import com.mathapp.panels.SubjectSelectionPanel;
import com.mathapp.panels.PlaceholderPanel;

/**
 * Главное окно приложения с CardLayout для переключения панелей
 */
public class MainFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    
    // Константы для идентификации панелей
    public static final String LOGIN_PANEL = "LOGIN";
    public static final String MAIN_MENU_PANEL = "MAIN_MENU";
    public static final String SUBJECT_SELECTION_PANEL = "SUBJECT_SELECTION";
    public static final String PLACEHOLDER_PANEL = "PLACEHOLDER";
    
    public MainFrame() {
        initializeFrame();
        setupPanels();
    }
    
    private void initializeFrame() {
        setTitle("Математическое приложение");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setMinimumSize(new Dimension(400, 300));
        setLocationRelativeTo(null); // Центрирование окна
        
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        add(mainPanel);
    }
    
    private void setupPanels() {
        // Создаем панели и передаем ссылку на MainFrame для навигации
        LoginPanel loginPanel = new LoginPanel(this);
        MainMenuPanel mainMenuPanel = new MainMenuPanel(this);
        SubjectSelectionPanel subjectSelectionPanel = new SubjectSelectionPanel(this);
        PlaceholderPanel placeholderPanel = new PlaceholderPanel(this);
        
        // Добавляем панели в CardLayout
        mainPanel.add(loginPanel, LOGIN_PANEL);
        mainPanel.add(mainMenuPanel, MAIN_MENU_PANEL);
        mainPanel.add(subjectSelectionPanel, SUBJECT_SELECTION_PANEL);
        mainPanel.add(placeholderPanel, PLACEHOLDER_PANEL);
        
        // Показываем начальную панель
        showPanel(LOGIN_PANEL);
    }
    
    /**
     * Метод для переключения между панелями
     * @param panelName имя панели для отображения
     */
    public void showPanel(String panelName) {
        cardLayout.show(mainPanel, panelName);
    }
}