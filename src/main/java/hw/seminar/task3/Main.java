package hw.seminar.task3;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Создать телефонный справочник с помощью Map - телефон это ключ, а имя значение.
 * Найти человека с самым маленьким номером телефона.
 * Найти номер телефона человека, чье имя самое большое в алфавитном порядке.
 */
public class Main {
    public static void main(String[] args) {
        Map<String, String> phoneBook = new HashMap<>();
        phoneBook.put("647", "Олег");
        phoneBook.put("5090", "Ольга");
        phoneBook.put("355664", "Тимофей");
        phoneBook.put("1000", "Игорь");
        phoneBook.put("22558", "Денис");

        System.out.println(minPhoneNumber(phoneBook));
        System.out.println(maxAlphabetNumber(phoneBook));
    }

    public static String minPhoneNumber(Map<String, String> phonebook){
        Set<Long> numbers = phonebook.keySet().stream().map(el -> Long.valueOf(el)).collect(Collectors.toSet());
        long number =  numbers.stream().min(Comparator.naturalOrder()).get();
        return String.format("Наименьший номер %s, владелец: %s" , number, phonebook.get(String.valueOf(number)));
    }

    public static String maxAlphabetNumber(Map<String, String> phonebook){
        Set<Map.Entry<String, String>> elements = phonebook.entrySet();
        Map.Entry<String, String> name =  elements.stream().max((entry1, entry2) -> entry1.getValue().compareTo(entry2.getValue())).get();
        return String.format("Наибольшее имя в алфавитном порядке: %s, номер телефона: %s", name.getValue(), name.getKey());
    }

}
