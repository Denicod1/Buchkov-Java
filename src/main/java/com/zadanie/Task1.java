package com.zadanie;

import javax.swing.*;
import java.awt.*;

public class Task1 {
    
    public static void execute() {
        JFrame frame = new JFrame("Задача 1: Операции с числами");
        frame.setSize(500, 400);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());
        
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        JLabel labelA = new JLabel("Число a:");
        JTextField fieldA = new JTextField();
        JLabel labelB = new JLabel("Число b:");
        JTextField fieldB = new JTextField();
        
        inputPanel.add(labelA);
        inputPanel.add(fieldA);
        inputPanel.add(labelB);
        inputPanel.add(fieldB);
        
        JTextArea resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(resultArea);
        
        JButton calculateButton = new JButton("Выполнить операции");
        calculateButton.addActionListener(e -> {
            try {
                int a = Integer.parseInt(fieldA.getText());
                int b = Integer.parseInt(fieldB.getText());
                
                StringBuilder result = new StringBuilder();
                
                // Сравнение
                if (a > b) {
                    result.append("a > b\n");
                } else if (a < b) {
                    result.append("a < b\n");
                } else {
                    result.append("a = b\n");
                }
                
                result.append("\n");
                
                // Арифметические операции
                result.append("Сложение: ").append(a).append(" + ").append(b).append(" = ").append(a + b).append("\n");
                result.append("Вычитание: ").append(a).append(" - ").append(b).append(" = ").append(a - b).append("\n");
                result.append("Умножение: ").append(a).append(" * ").append(b).append(" = ").append(a * b).append("\n");
                
                if (b != 0) {
                    result.append("Деление: ").append(a).append(" / ").append(b).append(" = ").append((double) a / b).append("\n");
                } else {
                    result.append("Деление: невозможно (деление на ноль)\n");
                }
                
                resultArea.setText(result.toString());
                
                // Также выводим в консоль
                System.out.println(result.toString());
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Пожалуйста, введите корректные целые числа!", "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(calculateButton, BorderLayout.SOUTH);
        
        frame.setVisible(true);
    }
}

