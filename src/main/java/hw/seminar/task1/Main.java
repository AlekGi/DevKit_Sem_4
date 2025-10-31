package hw.seminar.task1;

import java.util.*;

/**
 * Создать коллекцию мужских и женских имен с помощью интерфейса List.
 * Отсортировать коллекцию по количеству букв в слове. Разверните коллекцию.
 */
public class Main {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(Arrays.asList("Игорь", "Олег", "Тимофей", "Денис", "Ольга"));
        System.out.println("Изначальный список имен:\n" + names);
        sortByAlphabet(names);
        System.out.println("Сортировка по алфавиту:\n" + names);
        sortByLength(names);
        System.out.println("Сортировка по длине имени:\n" + names);
        reverseList(names);
        System.out.println("Реверс:\n" + names);
    }

    public static void sortByAlphabet(List<String> list){
        Collections.sort(list);
    }

    public static void sortByLength(List<String> list){
        list.sort(Comparator.comparing(String::length));
    }

    public static void reverseList(List<String> list){
        Collections.reverse(list);
    }
}
