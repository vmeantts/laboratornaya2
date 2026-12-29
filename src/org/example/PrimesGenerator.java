package org.example;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class PrimesGenerator implements Iterable<Integer> {

    private final int count;

    public PrimesGenerator(int count) {
        this.count = count;
    }

    private boolean isPrime(int number) {

        if (number < 2) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }

    @Override
    public Iterator<Integer> iterator() {

        return new Iterator<Integer>() {

            private int currentNumber = 2;
            private int generated = 0;

            @Override
            public boolean hasNext() {
                return generated < count;
            }

            @Override
            public Integer next() {

                if (!hasNext()) {
                    throw new NoSuchElementException();
                }

                while (!isPrime(currentNumber)) {
                    currentNumber++;
                }

                int prime = currentNumber;

                currentNumber++;
                generated++;

                return prime;
            }
        };
    }
}
