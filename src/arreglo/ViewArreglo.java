
package arreglo;

import java.util.Scanner;

public class ViewArreglo {
    public static void main(String[] args) {
        Scanner write = new Scanner(System.in);
        int option;
        System.out.println("Elige una de las siguientes opciones"
                            +"\n1. punto 1" + "\n2. punto 2"
                            + "\n3. punto 3" + "\n4. punto 4"
                            + "\n5. punto 5");
        option = write.nextInt();
       switch(option){
           case 1:                   
               Exercise1 exerciseOne = new Exercise1();
               exerciseOne.generatePrimeNumbers();
               exerciseOne.seePrimeNumbers();;
           break;
           case 2:
               Exercise2 exerciseTwo = new Exercise2();
               exerciseTwo.generateNumbers();
               exerciseTwo.seeNumbers();
           break;
           case 3:
               Exercise3 exerciseThree = new Exercise3();
               exerciseThree.generateRandomNumbers();
           break;
           case 4:
               Exercise4 exerciseFour = new Exercise4();
               exerciseFour.randomNumber();
               exerciseFour.largestNumber();
               exerciseFour.minorNumber();
           break;
           case 5:
               Exercise5 exerciseFive = new Exercise5();
               exerciseFive.randomNumbers();
           break;
           
        }
    
    }
}
