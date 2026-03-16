
package matrices;

import java.util.Random;

public class Exercise11 {
    int row,column;
    private int matrixRandom [][] = new int [row][column];
    
    public void createRowColumn(int row, int column){
        this.row = row;
        this.column = column;
        matrixRandom = new int[row][column];
    }
    
     public void matrixInicializated(){
        Random random = new Random();
        for(int row = 0 ; row < matrixRandom.length ; row++){
            for(int column = 0 ;column < matrixRandom[row].length ; column++){
                matrixRandom[row][column] = random.nextInt(100);
            }
        }
    }
     
        public void searchNumber(int number){
        for(int row = 0 ;row < matrixRandom.length ; row++){
            for(int column = 0 ; column < matrixRandom[row].length ; column++){
                if(matrixRandom[row][column] == number){
                    System.out.println(" Number Row is: "+row+" and column "+column);
                    return;
                }
            }
        }
        System.out.println(" that number doesn´t exist");
    } 
}
