
package matrices;

import java.util.Random;

public class Exercise12 {
    int number;
    private int matrixRandom [][] = new int [number][number];

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public int[][] getMatrixRandom() {
        return matrixRandom;
    }

    public void setMatrixRandom(int[][] matrixRandom) {
        this.matrixRandom = matrixRandom;
    }
    
    public void createRowColumn(int number){
        this.number = number;
        matrixRandom = new int[number][number];
    }
    
    public void createMatrix(){
        Random random = new Random();
        for(int row=0 ; row < matrixRandom.length ; row++){
            for(int column = 0 ; column < matrixRandom.length ; column++){
                matrixRandom[row][column] = random.nextInt(101) - 50;
            }
        }
        seeMatrix();
    }
    
    public void seeMatrix(){
        for(int row=0 ; row < matrixRandom.length ; row++){
            for(int column = 0 ; column < matrixRandom.length ; column++){
                System.out.print(matrixRandom[row][column] + " ");
            }
            System.out.println();
        }
    }
    
    public int secondaryDiagonal (){
        int addition = 0;
        for(int row = 0;row < matrixRandom.length ; row++){
            for(int column = 0 ; column < matrixRandom.length ; column++){
                if(row + column == matrixRandom.length - 1){
                    addition =addition + matrixRandom[row][column];
                }
            }
        }
        seeAdditionDiagonal(addition);
        return addition;
    }
    
    public void seeAdditionDiagonal(int addition){
        System.out.println("Addition is: ");
        System.out.println(addition);
    }
    
}
