package Collections;
import java.util.ArrayList;
import java.util.Collections;

public class ArrayLists {
    public static void main(String[] args) {
        ArrayList<String> cars = new ArrayList<String>();
        cars.add("toyota");
        cars.add("karan");
        cars.add("Lambo");
        cars.add("Aston Martin");
        cars.add(4, "Mazda");
        cars.set(1, "Nissan");
        String result = cars.get(2);
        System.out.println(result.concat("gini") + " " + cars.size());
        for (String car : cars) {
            System.out.println(cars);
        }
        ArrayList<Integer> numbers = new ArrayList<Integer>();
        numbers.add(13);
        numbers.add(234);
        numbers.add(354);
        numbers.add(5774);
        Collections.sort(numbers);
        Integer getList = numbers.get(2);
        for (Integer number : numbers) {
            if (getList.equals(number)) {
                System.out.println(getList);
            }
            for (Integer numberss : numbers) {
                System.out.println(numberss);
            }
        }
    }
}


