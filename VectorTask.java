import java.util.Vector;
import java.util.Random;
import java.util.ListIterator; 

public class VectorTask {

    public static void main(String[] args) {

        int initialCapacity = 5;
        Vector<Integer> collection = new Vector<>(initialCapacity);

        int finalSize = 10; 
        Random random = new Random();
        
        System.out.println("Початкова ємність: " + collection.capacity());
        System.out.println("Додаємо " + finalSize + " елементів (від -50 до 50)...");

        int minValue = Integer.MAX_VALUE;

        for (int i = 0; i < finalSize; i++) {

            int randomNumber = random.nextInt(101) - 50; 
            collection.add(randomNumber);
            
            if (randomNumber < minValue) {
                minValue = randomNumber;
            }
        }

        System.out.println("Початкова колекція: " + collection);
        System.out.println("Кінцева ємність (Vector автоматично зріс): " + collection.capacity());
        System.out.println("Знайдене мінімальне значення: " + minValue);
        System.out.println("---");

        ListIterator<Integer> it = collection.listIterator();

        while (it.hasNext()) {
            Integer currentElement = it.next();

            if (currentElement < 0) {
                it.set(minValue);
            }
        }

        System.out.println("Кінцева колекція (після заміни):");
        System.out.println(collection);
    }
}