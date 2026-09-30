import java.util.Collections;
import java.util.ArrayList;
import java.util.Set;
import java.util.Arrays;

public class Graph {
    // Keep these fields.
    private final int[][] adjacencyMatrix;
    private final int numberOfVertices;
    private int numberOfEdges;
    private final String name;

    // Constructor which builds the adjacency matrix, extracts the number of vertices and assigns the name of the graph. 
    public Graph(int n, String name) {
        adjacencyMatrix = new int[n][n];
        numberOfVertices = n;
        this.name = name;
    }

    // Intialises the adjacency matrix by iterating through each row as the reader interates through each line of the file.
    public void setAdjacencyMatrixRow(int vertex, ArrayList<Integer> edges) {
        for (int j = 0; j < numberOfVertices; j++) { 
            if (edges.contains(j)) {
                adjacencyMatrix[vertex][j] = 1;
            }
            else {
                adjacencyMatrix[vertex][j] = 0;
            }

        }
    }

    // Returns the adjacency matrix.
    public int[][] getAdjacencyMatrix() {
        return adjacencyMatrix;
    }

    // Useful method to help print the adjacency matrix to
    public String matrixToString() {
        String matrix = "";
        for (int i = 0; i < numberOfVertices; i++) {
            matrix += Arrays.toString(adjacencyMatrix[i]) + "\n";
        }
        return matrix;
    }

    // Based on the adjacency matrix calculates the number of edges of the graph.
    public void setNumberOfEdges() {
        int edges = 0;
        for (int i = 0; i < numberOfVertices; i++) {
            for (int j = i; j < numberOfVertices; j++) {
                edges += adjacencyMatrix[i][j];
            }
        }

        numberOfEdges = edges;
    }

    // Returns the number of edges of the graph.
    public int getNumberOfEdges() {
        return numberOfEdges;
    }

    // Returns the number of vertices of the graph.
    public int getNumberOfVertices() {
        return numberOfVertices;
    }

    //Returns the name of the graph.
    public String getName() {
        return name;
    }

    // Returns true if the graph is a complete graph.
    public boolean isComplete() {
        int completeNumberOfEdges = (numberOfVertices * (numberOfVertices - 1)) / 2;
        return numberOfEdges == completeNumberOfEdges;
    }

    // Returns true if the graph is a null graph.
    public boolean isNull() {
        return numberOfEdges == 0;
    }

    // Returns the degree Sequence of an adjacency matrix.
    public int[] degreeSequence() {
        ArrayList<Integer> degreeSequence = new ArrayList<>();

        // Iterates through each vertex (row of adjacency matrix) to calculate the degree of each matrix
        for (int i = 0; i < numberOfVertices; i++) {
            int degree = 0;
            for (int j = 0; j < numberOfVertices; j++) {
                if (adjacencyMatrix[i][j] == 1) {
                    degree++;
                }
            }

            degreeSequence.add(degree);
        }
        Collections.sort(degreeSequence);

        // Initializes the array and enters the degree sequence in correct order.
        int[] sequence = new int[degreeSequence.size()];
        for (int i = 0; i < degreeSequence.size(); i++) {
            sequence[i] = degreeSequence.get(i);
        }

        return sequence;
    }

    // Returns the vertex with the most edges.
    public int mostConnectedVertex() {
        int mostConnected = 0;
        int mostConnections = 0;

        // Utilizes a nested for-loop to iterate through each vertex and count the number of edges per each vertex. Then checks if that vertex is the most connected.
        for (int i = 0; i < numberOfVertices; i++) {
            int[] vertex = adjacencyMatrix[i];
            int edges = 0;
            for (int edge: vertex) {
                edges += edge;
            }

            if (edges > mostConnections) {
                mostConnected = i;
                mostConnections = edges;
            }
        }
        return mostConnected;
    }

    // Returns the matrix which shows how many walks of length k there are between vertices. In other words, the i,jth cell contains the number of paths of length exactly k between vertex i and vertex j.
    public int[][] kWalks(int k) throws MatrixMismatchException {
        Matrix matrix = new Matrix(adjacencyMatrix);
        int[][] kWalks = matrix.kMatrix(k);

        return kWalks;
    }

    // Returns the matrix which in the i,jth cell contains the length of the shortest walk between the ith and jth vertex.
    public int[][] shortestWalkMatrix() throws MatrixMismatchException {
        Matrix matrix = new Matrix(adjacencyMatrix);

        int[][] shortestWalk = new int[numberOfVertices][numberOfVertices];

        // Utilizes a nested for-loop and to iterate through each vertex pair.
        for (int i = 0; i < numberOfVertices; i++) {
            for (int j = 0; j < numberOfVertices; j++) {
                boolean walkExists = false;
                int k = 1;

                // Utilizes a while-loop to calculate the shortest-walk for each vertex pair.
                while (!walkExists && k <= numberOfVertices) { 
                    int[][] kWalks = matrix.kMatrix(k);
                    if (kWalks[i][j] > 0) {
                        shortestWalk[i][j] = k;
                        walkExists = true;
                    }
                    else {
                        k++;
                    }
                }
                // Condition to check if a vertex pair have no possible walk.
                if (k > numberOfVertices) {
                    shortestWalk[i][j] = 0;
                }
            }
        }

        return shortestWalk;
    }

}

