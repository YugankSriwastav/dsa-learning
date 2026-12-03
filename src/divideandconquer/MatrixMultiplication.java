package divideandconquer;

public class MatrixMultiplication {
    public static void main(String[] args) {

        int [][] a = {{1,2,3},{4,5,6},{7,8,9}};
        int [][] b = {{8,7,6},{5,4,3},{2,1,9}};
        int [][] c = new int[3][3];
        // code

        for (int i = 0; i < 3; i++) { // first matrix
            for (int j = 0; j < 3; j++) {  // second matrix outer loop
                for (int k = 0; k < 3; k++) {  // row/column for second matrix
                      c[i][k] = c[i][k]  + a[i][k] * b[k][j] ;
                }
            }
        }


        // printing the result matrix

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(STR."\{c[i][j]},");
            }
            System.out.println();
        }
    }

}
