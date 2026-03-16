
package arreglo;

import java.util.Random;

public class Exercise3 {
    private int large = 5;
    private int randomNumber[] = new int [large];
    private int factorialNumber[] = new int [large];
    
    public int[] getRandomNumber() {
        return randomNumber;
    }

    public void setRandomNumber(int[] randomNumber) {
        this.randomNumber = randomNumber;
    }

    public int[] getFactorialNumber() {
        return factorialNumber;
    }

    public void setFactorialNumber(int[] factorialNumber) {
        this.factorialNumber = factorialNumber;
    }
        
    public void generateRandomNumbers(){
        Random random = new Random();
        int number;
        int position=0;
        for(int index = 0 ; index < randomNumber.length ; index++){
            number = random.nextInt(9)+1;
            randomNumber[index]=number;
            int factorialResult =factorial(number); 
            addFactorialNumbers(factorialResult, position);
            position++;
        } 
        seeRandomNumbers();
        seeFactorialNumber();
        
    }
    
    public void seeRandomNumbers(){
        System.out.println("----- Random Numbers ------");
        for (int index = 0; index < randomNumber.length ; index++){
            System.out.println(randomNumber[index]+ " ");
        }
    }
    
    public int factorial(int number){
        int result=1;
        for (int index = 1 ; index <= number ; index++){
            result = result * index;
        }
        return result;
    }
    
    public void addFactorialNumbers(int result, int index){
        factorialNumber[index]= result;
        
    }
    
    public void seeFactorialNumber(){
        System.out.println("---------- Factorial ---------");
        for (int index = 0; index < factorialNumber.length ; index++){
            System.out.println(factorialNumber[index]+ " ");
        }
    }
}
