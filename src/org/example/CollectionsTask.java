package org.example;

import java.util.*;

public class CollectionsTask {

    public static void run() {

        int n = 20;
        Random random = new Random();

        // 1. Создание массива случайных чисел
        Integer[] array = new Integer[n];

        for (int i = 0; i < n; i++) {
            array[i] = random.nextInt(101);
        }

        System.out.println("1. Исходный массив: "
                + Arrays.toString(array));

        // 2. Создание списка
        List<Integer> numbers =
                new ArrayList<>(Arrays.asList(array));

        System.out.println("2. Список: " + numbers);

        // 3. Сортировка по возрастанию
        Collections.sort(numbers);

        System.out.println("3. По возрастанию: " + numbers);

        // 4. Сортировка в обратном порядке
        Collections.reverse(numbers);

        System.out.println("4. В обратном порядке: " + numbers);

        // 5. Перемешивание списка
        Collections.shuffle(numbers);

        System.out.println("5. Перемешанный список: " + numbers);

        // 6. Циклический сдвиг на один элемент
        Collections.rotate(numbers, 1);

        System.out.println("6. Циклический сдвиг: " + numbers);

        // Сохраняем исходные данные для следующих операций
        List<Integer> original = new ArrayList<>(numbers);

        // 7. Оставляем только уникальные элементы
        Set<Integer> uniqueSet = new LinkedHashSet<>(original);
        List<Integer> unique = new ArrayList<>(uniqueSet);

        System.out.println("7. Уникальные элементы: " + unique);

        // 8. Оставляем только дублирующиеся элементы
        List<Integer> duplicates = new ArrayList<>();

        for (Integer number : original) {
            if (Collections.frequency(original, number) > 1) {
                duplicates.add(number);
            }
        }

        System.out.println("8. Дублирующиеся элементы: " + duplicates);

        // 9. Получение массива из списка
        Integer[] resultArray = original.toArray(new Integer[0]);

        System.out.println("9. Полученный массив: "
                + Arrays.toString(resultArray));

        // 10. Подсчёт количества вхождений каждого числа
        Map<Integer, Integer> frequency = new HashMap<>();

        for (Integer number : original) {
            frequency.put(number,
                    frequency.getOrDefault(number, 0) + 1);
        }

        System.out.println("10. Частота чисел:");

        for (Map.Entry<Integer, Integer> entry : frequency.entrySet()) {
            System.out.println(entry.getKey()
                    + " встречается " + entry.getValue() + " раз(а)");
        }
    }
}
