package cat.itacademy.s01.t03.level1.exercise2;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Main {
    public static void main(String[] args) {
        List<Integer> numberList = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));

        ListIterator<Integer> iteratorList = numberList.listIterator(numberList.size());
        List<Integer> invertedList = new ArrayList<>();

        while (iteratorList.hasPrevious()) {
            invertedList.add(iteratorList.previous());
        }

        System.out.println("Original: " + numberList);
        System.out.println("Inverted: " + invertedList);
    }
}
