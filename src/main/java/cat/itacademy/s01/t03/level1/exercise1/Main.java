package cat.itacademy.s01.t03.level1.exercise1;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Month> months = new ArrayList<>();
        months.add(new Month("January"));
        months.add(new Month("February"));
        months.add(new Month("March"));
        months.add(new Month("April"));
        months.add(new Month("May"));
        months.add(new Month("June"));
        months.add(new Month("July"));
        months.add(new Month("September"));
        months.add(new Month("October"));
        months.add(new Month("November"));
        months.add(new Month("December"));

        System.out.println("Month in pos 8: " + months.get(7));

        System.out.println("Add \"August\" in position index 7");
        months.add(7,new Month("August"));
        System.out.println("New Month in pos 8: " + months.get(7) + "\n");

        Set<Month> hashMonths = new HashSet<>(months);

        System.out.println("Size before: " + hashMonths.size());

        System.out.println("Trying to add \"January\" to hashMonths.");
        boolean added = hashMonths.add(new Month("January"));

        System.out.println("Duplicate \"January\" added: " + added);
        System.out.println("Size after: " + hashMonths.size() + "\n");

        System.out.println("Months in ArrayList: ");
        Iterator<Month> iteratorList = months.iterator();

        while (iteratorList.hasNext()) {
            Month month = iteratorList.next();
            System.out.println(month);
        }

        System.out.println("\n\nMonths in HashSet: ");
        Iterator<Month> iteratorHash = hashMonths.iterator();

        while (iteratorHash.hasNext()) {
            Month month = iteratorHash.next();
            System.out.println(month);
        }
    }
}
