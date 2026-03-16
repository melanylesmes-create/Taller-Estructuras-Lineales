
package arrayList;

import java.util.ArrayList;
import java.util.Random;

public class Exercise6 {
    private ArrayList<Integer> randomNumber = new ArrayList<>();
    private int addition=0;
    
    public ArrayList<Integer> getRandomNumber() {
        return randomNumber;
    }

    public void setRandomNumber(ArrayList<Integer> randomNumber) {
        this.randomNumber = randomNumber;
    }
    
    public void randomNumbers(){
        Random random = new Random();
        int number;
        do{
            number = random.nextInt(21)-10;
            randomNumber.add(number);
            additionNumbers(number);
        }while(number !=10);
        seeRandomNumbers();
        seeAddition();
        mean();
    }
    
    public void seeRandomNumbers(){
        System.out.println("------SEE RANDOM NUMBERS ------");
        for (int index = 0; index < randomNumber.size(); index++) {
            System.out.println( index + ": " + randomNumber.get(index));
        }
    }
    
    public void additionNumbers(int number){
        addition += number;
    }
    
    public void seeAddition(){
        System.out.println("-------- Addition ----" +
                           "-) " + addition);
    }
    
    public void mean(){
        double resultMean = (double)addition /randomNumber.size();
        seeMean(resultMean);
    }
    
    public void seeMean(double resultMean){
        System.out.println("-------- Mean -----" +
                           "-) " + resultMean);
    }
    
}
