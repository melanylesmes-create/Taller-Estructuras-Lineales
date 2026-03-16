
package arrayList;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Exercise7 {
    private ArrayList<Integer> eveNumber = new ArrayList<>();
    Scanner write = new Scanner(System.in);
    
    public void addEvenNumbers(){
        Random random = new Random();
        for(int index = 2; index <=20 ; index+=2){
            eveNumber.add(index);
        }
        seeEvenNumbers();
    }
    
    public void seeEvenNumbers(){
            System.out.println(" " + eveNumber); 
    }
    
    public void insertNewNumber(){
        System.out.println("Write the new number: ");
        int number=write.nextInt();
        int index = 0;
        //mientras el numero sea mayor a las posiciones comparadas
        //seguira avanzando, si es menor se detendra
         while(index < eveNumber.size() && eveNumber.get(index) < number){
            index++;
        }
        eveNumber.add(index, number);
        seeInsertNewNumber();
    }
    
     public void deleteNumber(){
        System.out.print("Write the number you want delete: ");
        int number = write.nextInt();
        for(int index = 0; index < eveNumber.size() ; index++){
            if(eveNumber.get(index)==number){
                eveNumber.remove(index);
                break;
            }
        }
        seeDeleteNumber();
    }
    
    public void seeInsertNewNumber(){
            System.out.println(" " + eveNumber); 
    }
    
    public void seeDeleteNumber(){
            System.out.println(" " + eveNumber);        
    }
}
