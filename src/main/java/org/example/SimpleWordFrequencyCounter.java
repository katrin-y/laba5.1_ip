package org.example;

import java.io.*;
import java.util.*;

public class SimpleWordFrequencyCounter {

    public static void main(String[] args) {
        String filePath = "text.txt";

        try {
            Map<String, Integer> wordFrequency = new HashMap<>();

            // Чтение файла
            BufferedReader reader = new BufferedReader(new FileReader(filePath));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] words = line.split("[^a-zA-Z]+");

                for (String word : words) {
                    if (!word.isEmpty()) {
                        wordFrequency.put(word, wordFrequency.getOrDefault(word, 0) + 1);
                    }
                }
            }
            reader.close();

            System.out.println("Результаты подсчета частоты слов:");
            for (Map.Entry<String, Integer> entry : wordFrequency.entrySet()) {
                System.out.println("'" + entry.getKey() + "' встречается " + entry.getValue() + " раз(а)");
            }

        } catch (IOException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }
}