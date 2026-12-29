package org.example;

import java.util.*;

public class HumansTask {

    public static void run() {

        // 1. Создание списка объектов Human
        List<Human> humans = new ArrayList<>();

        humans.add(new Human("Ivan", "Petrov", 20));
        humans.add(new Human("Anna", "Ivanova", 19));
        humans.add(new Human("Petr", "Sidorov", 22));
        humans.add(new Human("Maria", "Petrova", 21));
        humans.add(new Human("Alex", "Ivanov", 20));
        humans.add(new Human("Olga", "Smirnova", 18));
        humans.add(new Human("Ivan", "Petrov", 20));

        System.out.println("Исходный список:");
        humans.forEach(System.out::println);

        // 2. HashSet
        Set<Human> hashSet = new HashSet<>(humans);

        System.out.println("\nHashSet:");
        hashSet.forEach(System.out::println);

        // 3. LinkedHashSet
        Set<Human> linkedHashSet = new LinkedHashSet<>(humans);

        System.out.println("\nLinkedHashSet:");
        linkedHashSet.forEach(System.out::println);

        // 4. TreeSet с естественным порядком
        Set<Human> treeSet = new TreeSet<>(humans);

        System.out.println("\nTreeSet:");
        treeSet.forEach(System.out::println);

        // 5. TreeSet с компаратором по фамилии
        Set<Human> lastNameSet =
                new TreeSet<>(new HumanComparatorByLastName());

        lastNameSet.addAll(humans);

        System.out.println("\nTreeSet по фамилии:");
        lastNameSet.forEach(System.out::println);

        // 6. TreeSet с анонимным компаратором по возрасту
        Set<Human> ageSet = new TreeSet<>(
                new Comparator<Human>() {
                    @Override
                    public int compare(Human h1, Human h2) {
                        return Integer.compare(
                                h1.getAge(), h2.getAge());
                    }
                }
        );

        ageSet.addAll(humans);

        System.out.println("\nTreeSet по возрасту:");
        ageSet.forEach(System.out::println);

        /*
         * 7. Объяснение различий:
         *
         * HashSet не сохраняет порядок элементов.
         * Одинаковые объекты удаляются благодаря equals() и hashCode().
         *
         * LinkedHashSet сохраняет порядок добавления элементов.
         * Одинаковые объекты также не дублируются.
         *
         * TreeSet автоматически сортирует элементы.
         * В данном случае используется compareTo().
         *
         * TreeSet с HumanComparatorByLastName сортирует
         * людей по фамилии. Люди с одинаковой фамилией
         * считаются одинаковыми для данного TreeSet.
         *
         * TreeSet с компаратором по возрасту сортирует
         * людей по возрасту. Люди одного возраста
         * считаются одинаковыми для данного TreeSet.
         */
    }
}
