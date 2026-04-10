import java.util.*;

class Car {
    String name;
    String type; // "medic", "police", "regular"

    Car(String name, String type) {
        this.name = name;
        this.type = type;
    }

    int getPriority() {
        if (type.equals("medic")) return 3;
        if (type.equals("police")) return 2;
        return 1;
    }

    @Override
    public String toString() {
        return name + " (" + type + ")";
    }
}

public class Main2 {
    public static void main(String[] args) {
        // Вариант 1: медицина важнее полиции
        PriorityQueue<Car> queue1 = new PriorityQueue<>((a, b) -> {
            int cmp = Integer.compare(b.getPriority(), a.getPriority());
            return cmp;
        });

        // Вариант 2: полиция важнее медицины
        PriorityQueue<Car> queue2 = new PriorityQueue<>((a, b) -> {
            int priorityA = a.type.equals("police") ? 3 : (a.type.equals("medic") ? 2 : 1);
            int priorityB = b.type.equals("police") ? 3 : (b.type.equals("medic") ? 2 : 1);
            return Integer.compare(priorityB, priorityA);
        });

        // Добавляем машины
        Car[] cars = {
            new Car("Toyota", "regular"),
            new Car("Skoda", "police"),
            new Car("Ford", "medic"),
            new Car("BMW", "regular"),
            new Car("Audi", "police")
        };

        System.out.println("=== Медицина важнее ===");
        for (Car c : cars) queue1.add(c);
        while (!queue1.isEmpty()) {
            System.out.println(queue1.poll());
        }

        System.out.println("\n=== Полиция важнее ===");
        for (Car c : cars) queue2.add(c);
        while (!queue2.isEmpty()) {
            System.out.println(queue2.poll());
        }
    }
}
