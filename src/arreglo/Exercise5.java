
package arreglo;

import java.util.Random;

public class Exercise5 {
    private int randomNumbers[] = new int[20];
    private int invertNumbers[] = new int[20];

    public int[] getRandomNumbers() {
        return randomNumbers;
    }

    public void setRandomNumbers(int[] randomNumbers) {
        this.randomNumbers = randomNumbers;
    }
    
    public void randomNumbers(){
        Random random =new Random();
        int number, position=0;
        for (int index = 0; index < randomNumbers.length; index++){
            number = random.nextInt(30);
            randomNumbers[index] = number;
            int invert=invertNumber(number);
            addNumberInvert(invert,position);
            position++;
        } 
        seeRandomNumbers();
    }
    
    public void seeRandomNumbers(){
        System.out.println("---------RANDOM NUMBERS---------");
        for (int index = 0; index < randomNumbers.length; index++){
            System.out.println((index+1) +"). " + randomNumbers[index]);
        }
        seeInvertNumbers();
    }
    
    public int invertNumber(int number){
        int invert=0;
        while(number>0){
        invert = invert * 10 + number % 10; // Tomamos el último dígito y lo agregamos
        number = number / 10; 
        }
        return invert;
        
    }
    
    public void addNumberInvert(int invert, int position){
        invertNumbers[position]=invert;
    }
    
     public void seeInvertNumbers(){
          System.out.println("---------INVERT NUMBERS---------");
        for (int index = 0; index < invertNumbers.length; index++){
            System.out.println((index+1) +"). " + invertNumbers[index]);
        }
    }
}
