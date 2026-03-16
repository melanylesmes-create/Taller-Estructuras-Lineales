
package arrayList;
import java.util.Scanner;

public class ViewArrayList {

    public static void main(String[] args) {
       Scanner write = new Scanner(System.in);
        int option;
        System.out.println("Elige una de las siguientes opciones"
                            +"\n1. punto 6" + "\n2. punto 7"
                            + "\n3. punto 8" + "\n4. punto 9"
                            + "\n5. punto 10");
        option = write.nextInt();
       switch(option){
           case 1:                   
               Exercise6 exerciseSix = new Exercise6();
               exerciseSix.randomNumbers();
           break;
           case 2:
               Exercise7 exerciseSeven = new Exercise7();
               exerciseSeven.addEvenNumbers();
               exerciseSeven.insertNewNumber();
               exerciseSeven.deleteNumber();
           break;
           case 3:
               Exercise8 exerciseEight = new Exercise8();
               exerciseEight.randomNumber();
               exerciseEight.frequencyTable();
           break;
           case 4:
               Exercise9 exerciseNine = new Exercise9();
               exerciseNine.randomNumbers();
               exerciseNine.seeList();
               exerciseNine.ascendingNumbers();
               exerciseNine.descendingNumbers();
               exerciseNine.separateNumbers();
           break;
           case 5:
               Exercise10 exerciseTen = new Exercise10();
               exerciseTen.loadData();
               exerciseTen.printAll("All matches");
               exerciseTen.showVisitorWins();
               exerciseTen.countBarcelonaWins();
               exerciseTen.countHomeWins();
               exerciseTen.removeNonDraws();
                 
           break;
           
        }
    
    }
    }
    

