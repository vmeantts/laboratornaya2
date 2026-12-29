package org.example;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class PrimesGeneratorTest {

    public static void run() {

        int n = 15;

        PrimesGenerator generator = new PrimesGenerator(n);

        List<Integer> primes = new ArrayList<>();

        // Прямой порядок через Iterator
        Iterator<Integer> iterator = generator.iterator();

        System.out.println("Простые числа в прямом порядке:");

        while (iterator.hasNext()) {
            int prime = iterator.next();
            primes.add(prime);
            System.out.print(prime + " ");
        }

        // Обратный порядок через ListIterator
        System.out.println("\n\nПростые числа в обратном порядке:");

        ListIterator<Integer> reverseIterator =
                primes.listIterator(primes.size());

        while (reverseIterator.hasPrevious()) {
            System.out.print(reverseIterator.previous() + " ");
        }

        System.out.println();
    }
}
