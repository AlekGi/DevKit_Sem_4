package hw.seminar.task2;

import java.util.*;

/**
 * Создать коллекцию мужских и женских имен с помощью интерфейса List - добавить повторяющиеся значения.
 * Получить уникальный список Set на основании List.
 * Определить наименьший элемент (алфавитный порядок).
 * Определить наибольший элемент (по количеству букв в слове, но в обратном порядке).
 * Удалить все элементы, содержащие букву 'А'.
 */
public class Main {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(Arrays.asList("Игорь", "Олег", "Тимофей", "Денис", "Ольга", "Игорь", "Олег", "Ольга"));

        Set<String> convertedNames = convertListToSet(names);
        String minName = firstAlphOfName(convertListToSet(names));
        List<String> minAndMax = minAndMaxLengthName(convertedNames);


        System.out.println("Изначальный список имен:\n" + names);
        System.out.println("Уникальный список Set на основании List:\n" + convertedNames);
        System.out.println("Определить наименьший элемент (алфавитный порядок):\n" + minName);
        System.out.printf("Наименьшее по длине имя: %s. Наибольшее по длине имя: %s", minAndMax.get(0), minAndMax.get(1));
        removeByChar(convertedNames, 'А');
        System.out.println("\nИмена без буквы А: "+ convertedNames);

    }

    public static Set<String> convertListToSet(List<String> list) {
        return new HashSet<>(list);
    }

    public static String firstAlphOfName(Set<String> names) {
        return names.stream().min(Comparator.naturalOrder()).orElse(null);
    }

    public static List<String> minAndMaxLengthName(Set<String> names) {
        List<String> resultNames = new ArrayList<>();
        resultNames.add(names.stream().min(Comparator.comparing(String::length)).orElse(null));
        resultNames.add(names.stream().max(Comparator.comparing(String::length)).orElse(null));
        return resultNames;
    }

    public static void removeByChar(Set<String> names, char symbol){
        names.removeIf(name -> name.toLowerCase().contains(String.valueOf(symbol)));
        names.removeIf(name -> name.toUpperCase().contains(String.valueOf(symbol)));
    }
}
