
package arrayList;

import java.util.ArrayList;
import java.util.Random;

public class Exercise8 {
    private ArrayList<Integer> randomNumbers = new ArrayList<>();
    
    public void randomNumber(){
        Random random = new Random();
        for(int index = 0; index < 100; index++){
            randomNumbers.add(random.nextInt(20) + 1);
        }
    }
    public void frequencyTable(){
        int frequency = 0;
        int numMostRepeated= 0;
        //como los numeros estan de 1 a 20
        for(int number = 1; number <= 20; number++){
            int count = 0;
           for(int index = 0; index < randomNumbers.size(); index++){
                if(randomNumbers.get(index) == number){
                    count++;
                }
            }
        System.out.println(" Number | frequency");
        //imprime la frecuencia de cada número
        System.out.println(" "+number + "  --- " + " " +count);
        if(count > frequency){
            frequency = count;
            numMostRepeated = number;
        }
        }
        seeFrequencyTable(frequency, numMostRepeated);
    }
    
    public void seeFrequencyTable(int frequency, int numMostRepeated){
        System.out.println("Most repeated number: " + numMostRepeated);
        System.out.println("Frequency: " + frequency);
    }
}
