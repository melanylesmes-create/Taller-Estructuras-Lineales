
package arreglo;

public class Exercise2 {
    private int evenNumbers [] = new int [100];
    private int position = 0;
    private int line = 1;
    public int[] getEvenNumbers() {
        return evenNumbers;
    }

    public void setEvenNumbers(int[] evenNumbers) {
        this.evenNumbers = evenNumbers;
    }
    
    public void generateNumbers(){
        int number = 0;
        while(position < evenNumbers.length){
            if(selectEvenNumbers(number)){
                addNumbers(number);
            }
            number++;
        }       
    }
    
    public boolean selectEvenNumbers(int number){
        if (number % 2 == 0){
            return true;
        }        
        return false;
    }
    
    public void addNumbers(int number){
        if(position < evenNumbers.length){
        evenNumbers[position]=number;
        position ++;
        }
    }
    
    public void seeNumbers(){
        for (int index = 0; index < evenNumbers.length ; index++){
            if(index % 10 == 0){
                System.out.print("\n Linea " + (line++) + " : ");
            }
            System.out.print(" " + evenNumbers[index]);
        }
        System.out.println(" ");
    }
}
