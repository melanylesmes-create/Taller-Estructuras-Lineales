
package arreglo;

public class Exercise1 {
    private int primeNumbers [] = new int [10];
    private int position=0;
    public int[] getPrimeNumbers() {
        return primeNumbers;
    }

    public void setPrimeNumbers(int[] primeNumbers) {
        this.primeNumbers = primeNumbers;
    }
    
    public void generatePrimeNumbers(){
        int number=0;
        //Mientras el arreglo no este lleno
        while(position < primeNumbers.length){
           number++;
           //Evalua el retorno si es True pasa al if
           if(selectPrimeNumbers(number)){
            addPrimeNumbers(number);
            }
        }
    }
    
    public boolean selectPrimeNumbers(int number){
        if (number<=1){
            return false;
        }       
        for(int i = 2; i < number ; i++){
            //sigue aumentando hasta que entre al if
            //sino encuentra retorna a true
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
    
    public void addPrimeNumbers(int number){
        if(position < primeNumbers.length){
        primeNumbers[position] = number;
        position++;
        }
    }
    
    public void seePrimeNumbers(){
        for(int index = 0;index < primeNumbers.length ; index++){
            System.out.println((index + 1) + ") " + primeNumbers[index] );
        }
    }
}
