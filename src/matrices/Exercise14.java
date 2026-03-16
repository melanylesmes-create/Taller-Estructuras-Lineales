/*La transpuesta de una matriz: Una matriz transpuesta es una matriz 
donde las filas se convierten en columnas y las columnas en filas.*/
package matrices;

public class Exercise14 {
    private int[][] matrixNormal = {{2, 3, 4}, {5, 6, 7}};
    
    public void seePrincipalMatrix() {
        System.out.println("Matrix:");
        for (int row = 0; row < matrixNormal.length; row++) {
            for (int column = 0; column < matrixNormal[row].length; column++) {
                System.out.print(matrixNormal[row][column] + " ");
            }
            System.out.println();
        }
    }
    
    public void transposeMatrix() {
        int rows = matrixNormal.length;
        int cols = matrixNormal[0].length;
        int transposeMatrix [][]= new int[cols][rows];
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                transposeMatrix[col][row] = matrixNormal[row][col];
            }
        }
        seeTransposeMatrix(transposeMatrix);
    }
    public void seeTransposeMatrix(int transposeMatrix[][]) {
        System.out.println("Matrix Transpose:");
        for (int row = 0; row < transposeMatrix.length; row++) {
            for (int column = 0; column < transposeMatrix[row].length; column++){
                System.out.print(transposeMatrix[row][column] + " ");
            }
            System.out.println();
        }
    }
}
