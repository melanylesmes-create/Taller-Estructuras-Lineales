
package arreglo;

import java.util.Random;

public class Exercise4 {
    private int randomNumbers[] = new int [25];

    public int[] getRandomNumbers() {
        return randomNumbers;
    }

    public void setRandomNumbers(int[] randomNumbers) {
        this.randomNumbers = randomNumbers;
    }
    
    public void randomNumber(){
        Random random = new Random();
        int number, position=0;
        for (int index =0; index < randomNumbers.length; index++){
            number = random.nextInt(100)-50;
            randomNumbers[index]= number;
        }
        seeNumbers();
    }
    
    public void seeNumbers(){
        for(int index =0; index < randomNumbers.length; index++){
            System.out.println((index+1)+"). " + randomNumbers[index]);
        }
        
    }
    
    public void seeLargestNumber(int largestNumber){
        System.out.println("---- LARGEST NUMBER ---" + 
                           "\n" + largestNumber);
    }
    
    public void seeMinorNumber(int minorNumber){
        System.out.println("---- MINOR NUMBER ---" + 
                           "\n" + minorNumber);
    }
    
    public void minorNumber(){
        int minorNumber = randomNumbers[0];
        for(int index =0; index < randomNumbers.length; index++){
            if(randomNumbers[index]<minorNumber){
                minorNumber = randomNumbers[index];
            }
        }
        seeMinorNumber(minorNumber);
    }
    
    public void largestNumber(){
        int largestNumber = randomNumbers[0];
        for(int index =0; index < randomNumbers.length; index++){
            if(randomNumbers[index]>largestNumber){
                largestNumber = randomNumbers[index];
            }
        }
        seeLargestNumber(largestNumber);
    }
}
