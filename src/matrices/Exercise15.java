
package matrices;

import java.util.Random;
import java.util.Scanner;

public class Exercise15 {
    private int matrix[][];

    public void createMatrix() {
        Scanner write = new Scanner(System.in);
        System.out.print("Number row: ");
        int row = write.nextInt();
        System.out.print("Number column: ");
        int col = write.nextInt();
        matrix = new int[row][col];
        addRandom();
    }
    
    public void addRandom() {
        Random random = new Random();
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                matrix[row][column] = random.nextInt(100);
            }
        }
        seeMatrix();
    }
    
    public void changeRows() {
        for (int column = 0; column < matrix[0].length; column++) {
            int temporal = matrix[0][column];
            matrix[0][column] = matrix[1][column];
            matrix[1][column] = temporal;
        }
    }
    
    public void seeMatrix() {
        System.out.println("-------------------------------------------");
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                System.out.print(matrix[row][column] + " ");
            }
            System.out.println();
        }
    }
    
}
