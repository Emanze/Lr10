import java.util.Scanner;
import java.util.Set;
import java.util.LinkedHashSet;
import java.util.Iterator;

public class SetIteratorDemo {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введіть числа у вигляді одного рядка (наприклад: 1, 2, 3, 4, 4, 5):");
        String inputLine = scanner.nextLine();
        
        Set<Integer> numberSet = new LinkedHashSet<>();

        String[] numbersAsStrings = inputLine.split(",");

        for (String numStr : numbersAsStrings) {
            try {
                int number = Integer.parseInt(numStr.trim());
                
                numberSet.add(number);
                
            } catch (NumberFormatException e) {
                System.out.println("Попередження: '" + numStr + "' не є числом і буде проігноровано.");
            }
        }

        System.out.println("---");
        System.out.println("Множина (Set), що утворилася (дублікати видалено): " + numberSet);

        Iterator<Integer> it = numberSet.iterator();
        
        StringBuilder outputString = new StringBuilder();

        while (it.hasNext()) {
            Integer currentNumber = it.next();
           
            outputString.append(currentNumber);
    
            if (it.hasNext()) {
                outputString.append(", ");
            }
        }

        System.out.println("---");
        System.out.println("Змінений рядок (побудований за допомогою Iterator):");
        System.out.println(outputString.toString());
        
        scanner.close();
    }
}