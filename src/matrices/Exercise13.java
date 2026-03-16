
package matrices;

import java.util.Random;

public class Exercise13 {
     int number;
    private int matrixRandom [][] = new int [number][number];
    
      public void createRowColumn(int number){
        this.number = number;
        matrixRandom = new int[number][number];
    }
    
    public void createMatrix(){
        Random random = new Random();
        for(int row=0 ; row < matrixRandom.length ; row++){
            for(int column = 0 ; column < matrixRandom.length ; column++){
                matrixRandom[row][column] = random.nextInt(50);
            }
        }
    }
    
     public boolean symmetric(){

        for(int row = 0 ;row < matrixRandom.length ; row++){
            for(int column = 0 ; column < matrixRandom.length ; column++){
                if(matrixRandom[row][column] != matrixRandom[column][row]){
                    return false;
                }
            }
        }
        return true;
    }
    
     public void seeCorners(){
         System.out.println("-------------------------------------");
        int size = matrixRandom.length;

        System.out.println("Esquina 1: "+matrixRandom[0][0]);
        System.out.println("Esquina 2: "+matrixRandom[0][size-1]);
        System.out.println("Esquina 3: "+matrixRandom[size-1][0]);
        System.out.println("Esquina 4: "+matrixRandom[size-1][size-1]);
        seeMatrix();
    }
     
     public void seeMatrix(){
         System.out.println("----------------------------------------");
        for(int row=0 ; row < matrixRandom.length ; row++){
            for(int column = 0 ; column < matrixRandom.length ; column++){
                System.out.print(matrixRandom[row][column] + " ");
            }
            System.out.println();
        }
    }
}
