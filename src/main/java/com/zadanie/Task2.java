package com.zadanie;

import javax.swing.*;
import java.awt.*;

public class Task2 {
    
    public static void execute() {
        JFrame frame = new JFrame("Задача 2: Сравнение строк");
        frame.setSize(500, 300);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());
        
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        JLabel labelA = new JLabel("Строка a:");
        JTextField fieldA = new JTextField();
        JLabel labelB = new JLabel("Строка b:");
        JTextField fieldB = new JTextField();
        
        inputPanel.add(labelA);
        inputPanel.add(fieldA);
        inputPanel.add(labelB);
        inputPanel.add(fieldB);
        
        JTextArea resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        
        JButton compareButton = new JButton("Сравнить строки");
        compareButton.addActionListener(e -> {
            String a = fieldA.getText();
            String b = fieldB.getText();
            
            String result;
            if (a.equals(b)) {
                result = "Строки идентичны";
            } else {
                result = "Строки неидентичны";
            }
            
            resultArea.setText(result);
            
            // Также выводим в консоль
            System.out.println(result);
        });
        
        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(resultArea, BorderLayout.CENTER);
        frame.add(compareButton, BorderLayout.SOUTH);
        
        frame.setVisible(true);
    }
}

