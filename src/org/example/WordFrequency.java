package org.example;

import java.util.HashMap;
import java.util.Map;

public class WordFrequency {

    public static void run() {

        String text = "Java is a popular programming language. "
                + "Java is powerful and Java is easy to learn. "
                + "Programming with Java is interesting.";

        // Приведение текста к нижнему регистру
        text = text.toLowerCase();

        // Удаление знаков препинания
        text = text.replaceAll("[^a-z\\s]", "");

        // Разделение текста на слова
        String[] words = text.trim().split("\\s+");

        // Подсчёт частоты слов
        Map<String, Integer> frequency = new HashMap<>();

        for (String word : words) {

            frequency.put(word,
                    frequency.getOrDefault(word, 0) + 1);
        }

        System.out.println("Исходный текст:");
        System.out.println(text);

        System.out.println("\nЧастота встречаемости слов:");

        for (Map.Entry<String, Integer> entry
                : frequency.entrySet()) {

            System.out.println(entry.getKey()
                    + " : " + entry.getValue());
        }

        System.out.println("\nКоличество различных слов: "
                + frequency.size());
    }
}
