package com.zadanie;

import javax.swing.*;
import java.awt.*;

public class Task3 {
    
    public static void execute() {
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        
        JFrame frame = new JFrame("Задача 3: Чётные числа");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());
        
        JTextArea resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        
        StringBuilder result = new StringBuilder();
        result.append("Исходный массив: [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]\n\n");
        result.append("Чётные числа:\n");
        
        for (int num : array) {
            if (num % 2 == 0) {
                result.append(num).append(" ");
                System.out.print(num + " ");
            }
        }
        
        System.out.println(); // Переход на новую строку в консоли
        
        resultArea.setText(result.toString());
        
        JScrollPane scrollPane = new JScrollPane(resultArea);
        frame.add(scrollPane, BorderLayout.CENTER);
        
        frame.setVisible(true);
        frame.toFront();
        frame.requestFocus();
    }
}

