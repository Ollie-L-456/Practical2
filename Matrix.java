public class Matrix {
    private int[][] data;
    private int size;

    public Matrix(int[][] matrix) {
        size = matrix.length;

        this.data = new int[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                this.data[i][j] = matrix[i][j];
            }
        }
    }

    // Assumes the matrices are of same dimensions since the MatrixMismatchException class checks for such. 
    public Matrix multiply(int[][] matrix2) throws MatrixMismatchException {
        if (data.length != matrix2.length || data[0].length != matrix2[0].length) {
            throw new MatrixMismatchException(data, matrix2);
        }
        int[][] newData = new int[data.length][data.length];

        // Utilizes a nested for-loop to extract the row of 1 matrix and the column of another at each index to calculate the dot product for every index.
        for (int i = 0; i < data.length; i++) {
            int[] vertexRow = data[i];
            for (int j = 0; j < data.length; j++) {
                int[] vertexColumn = matrix2[j];
                newData[i][j] = multiplyVectors(vertexRow, vertexColumn);
            }
        }

        Matrix newMatrix = new Matrix(newData);
        return newMatrix;
    }

    public int[][] getMatrix() {
        return data;
    }

    // Calculates the number of walks of length k for a given adjacency matrix.
    public int[][] kMatrix(int k) throws MatrixMismatchException {
        Matrix kMatrix = new Matrix(data);
        for (int i = 1; i < k; i++) {
            kMatrix = kMatrix.multiply(data);
        }
        return kMatrix.getMatrix();
    }

    // Calculates the dot-product of two vectors. 
    public int multiplyVectors(int[] vector1, int[] vector2) {
        int dotProduct = 0;
        for (int i = 0; i < data.length; i++) {
            dotProduct += (vector1[i] * vector2[i]);
        }
        return dotProduct;
    }
}