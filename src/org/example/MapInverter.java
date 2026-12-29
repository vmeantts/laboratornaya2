package org.example;

import java.util.HashMap;
import java.util.Map;

public class MapInverter {

    public static <K, V> Map<V, K> invert(Map<K, V> map) {

        Map<V, K> result = new HashMap<>();

        for (Map.Entry<K, V> entry : map.entrySet()) {

            result.put(entry.getValue(), entry.getKey());
        }

        return result;
    }

    public static void run() {

        Map<Integer, String> original = new HashMap<>();

        original.put(1, "Apple");
        original.put(2, "Banana");
        original.put(3, "Orange");
        original.put(4, "Grape");

        System.out.println("Исходная Map:");
        System.out.println(original);

        Map<String, Integer> inverted = invert(original);

        System.out.println("\nMap после обмена ключей и значений:");
        System.out.println(inverted);
    }
}
