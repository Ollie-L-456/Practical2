public class MatrixMismatchException extends Exception {

    // Checks the adjacency matrix is a square and has the same dimensions as that of the matrix it is being mutliplied with.
    public MatrixMismatchException(int[][] matrix1, int[][] matrix2) {
        super("Matrices are not square and of same dimensions (" + matrix1.length + " x "  + matrix1[0].length + ") and (" + matrix2.length + " x " + matrix2[0].length + ")");
    }

}