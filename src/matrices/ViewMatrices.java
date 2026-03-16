
package matrices;

import java.util.Scanner;

public class ViewMatrices {

    public static void main(String[] args) {
       Scanner write = new Scanner(System.in);
        int option;
        System.out.println("Elige una de las siguientes opciones"
                            +"\n1. punto 11" + "\n2. punto 12"
                            + "\n3. punto 13" + "\n4. punto 14"
                            + "\n5. punto 15");
        option = write.nextInt();
       switch(option){
           case 1:                   
               Exercise11 exerciseEleven = new Exercise11();
               System.out.println("Write number rows and columns");
               int row = write.nextInt();
               int column =write.nextInt();
               exerciseEleven.createRowColumn(row,column);
               exerciseEleven.matrixInicializated();
               System.out.println("Write one number : ");
               int number= write.nextInt();
               exerciseEleven.searchNumber(number);
           break;
           case 2:
               Exercise12 exerciseTwelve = new Exercise12();
               System.out.println("Write one number for create matrix: ");
               int number1 = write.nextInt();
               exerciseTwelve.createRowColumn(number1);
               exerciseTwelve.createMatrix();
               exerciseTwelve.secondaryDiagonal();
           break;
           case 3:
               Exercise13 exerciseThirteen = new Exercise13();
               System.out.println("Write one number for create matrix: ");
               int number2 = write.nextInt();
               exerciseThirteen.createRowColumn(number2);
               exerciseThirteen.createMatrix();
               exerciseThirteen.symmetric();
               exerciseThirteen.seeCorners();
           break;
           case 4:
               Exercise14 exerciseFourteen = new Exercise14();
               exerciseFourteen.seePrincipalMatrix();
               exerciseFourteen.transposeMatrix();
           break;
           case 5:
               Exercise15 exerciseFifteen = new Exercise15();
               exerciseFifteen.createMatrix();
               exerciseFifteen.changeRows();
               exerciseFifteen.seeMatrix();             
           break;
           
        }
    
    }
}
    
