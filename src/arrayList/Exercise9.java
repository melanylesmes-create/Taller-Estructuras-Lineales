
package arrayList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Exercise9 {
    private ArrayList<Integer> randomNumbers = new ArrayList<>();
    private ArrayList<Integer> evenNumbers = new ArrayList<>();
    private ArrayList<Integer> oddNumbers = new ArrayList<>();

    public void randomNumbers() {
        Random random = new Random();
        for (int index = 0; index < 20; index++) {
            randomNumbers.add(random.nextInt(100) + 1);
        }
    }

    public void seeList() {
        System.out.println("------------------------------------");
        System.out.println(" " + randomNumbers); 
    }
    
    public void ascendingNumbers() {
        //libreria para organizar
        Collections.sort(randomNumbers);
        seeList();
    }

    public void descendingNumbers() {
        //Collections.reverseOrder organiza de manera inversa
        Collections.sort(randomNumbers, Collections.reverseOrder());
        seeList();
    }

    public void separateNumbers() {
        for (int number : randomNumbers) {
            if (number % 2 == 0) {
                evenNumbers.add(number);
            } else {
                oddNumbers.add(number);
            }
        }
        seeEvenNumbers();
        seeOddNumbers();
    }
    
    public void seeEvenNumbers(){
        System.out.println("-----------------------");
        System.out.println(evenNumbers);
    }
    
    public void seeOddNumbers(){
        System.out.println("-----------------------");
        System.out.println(oddNumbers);
    }
}
