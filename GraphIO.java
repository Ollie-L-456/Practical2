import java.io.FileReader;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.Reader;
import java.io.Writer;
import java.io.FileNotFoundException;
import java.io.IOException;

import java.util.Map;
import java.util.HashMap;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Arrays;

import javax.json.stream.JsonGenerator;
import javax.json.stream.JsonGeneratorFactory;
import javax.json.stream.JsonParser;
import javax.json.stream.JsonParserFactory;
import javax.json.Json;

public class GraphIO {

    // Creates a Graph object where the name of the graph is the filename.
    public Graph parseGraph(String filename) {

        // Validates the file supplied in the argument is a .txt.
        if (!filename.endsWith(".txt")) {
            System.out.println("Error, invalid file type.");
            return null;
        }

        int numberOfVertices = 0;        

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String totalVertices = reader.readLine();
            numberOfVertices = Integer.parseInt(totalVertices.trim());

            if (numberOfVertices <= 0) {
                System.out.println("Invalid number of vertices.");
                return null;
            }
            int currentVertex = 0;

            Graph graph = new Graph(numberOfVertices, filename);

            String line;
            int lineNum = 0;
            while ((line = reader.readLine()) != null && !line.isEmpty()) {
                line.trim();

                // Prevents an Array Index out of bounds error if the dataset has more vertices then it initally declares.
                if (lineNum >= numberOfVertices) {
                    System.out.println("Invalid data, more vertices than were initially declared.");
                    return null;
                }

                // Creates an ArrayList to parse the edges of a given vertex into the adjacency matrix.
                String[] neighbors = line.split(" ");
                ArrayList<Integer> edges = new ArrayList<>();
                for (int i = 1; i < neighbors.length; i++) {
                    edges.add(Integer.parseInt(neighbors[i]));
                }
                graph.setAdjacencyMatrixRow(currentVertex, edges);

                currentVertex++;
                lineNum++;
            }
            graph.setNumberOfEdges();

            return graph;
        }

        catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
            return null;
        }

        catch (IOException e) {
            System.out.println("IO Exception: " + e.getMessage());
            return null;
        }

        catch (NumberFormatException e) {
            System.out.println("Invalid value in " + filename + ". " + e.getMessage());
            return null;
        }
    }

    // Outputs the adjacency matrix, and all calculated properties for an array of graphs into a JSON file.
    public void toJSON(String filename, Graph[] graphs) {
        Map<String, Object> properties = new HashMap<>();
        properties.put(JsonGenerator.PRETTY_PRINTING, true);

        try (Writer writer = new FileWriter(filename)) {
            JsonGeneratorFactory factoryWrite = Json.createGeneratorFactory(properties);
            JsonGenerator generator = factoryWrite.createGenerator(writer);

            generator.writeStartObject();
            for (int i = 0; i < graphs.length; i++) {
                Graph graph = graphs[i];

                generator.writeStartObject(graph.getName());

                // Iterates through each value of an adjacency matrix to write each value into JSON file.
                generator.writeStartArray("adjacency_matrix");
                int[][] adjacencyMatrix = graph.getAdjacencyMatrix();
                for (int a = 0; a < adjacencyMatrix.length; a++) {
                    generator.writeStartArray();
                    for (int b = 0; b < adjacencyMatrix[a].length; b++) {
                        generator.write(adjacencyMatrix[a][b]);
                    }
                    generator.writeEnd();
                }
                generator.writeEnd();

                generator.write("number_of_vertices", graph.getNumberOfVertices());
                generator.write("number_of_edges", graph.getNumberOfEdges());
                generator.write("is_complete", graph.isComplete());
                generator.write("is_null", graph.isNull());
                generator.write("most_connected_vertex", graph.mostConnectedVertex());

                // Iterates through each value of a degree sequence to write each value into JSON file.
                int[] degreeSequence = graph.degreeSequence();
                generator.writeStartArray("degree_sequence");
                for (int j = 0; j < degreeSequence.length; j++) {
                    generator.write(degreeSequence[j]);

                }
                generator.writeEnd();

                generator.writeStartArray("shortest_walk_matrix");

                // Iterates through each value of an shortest-walk matrix to write each value into JSON file.
                int[][] shortestWalkMatrix = graph.shortestWalkMatrix();
                for (int a = 0; a < shortestWalkMatrix.length; a++) {
                    generator.writeStartArray();
                    for (int b = 0; b < shortestWalkMatrix.length; b++) {
                        generator.write(shortestWalkMatrix[a][b]);
                    }
                    generator.writeEnd();
                }
                generator.writeEnd();

                generator.writeEnd();
            }
            generator.writeEnd();

            generator.close();
        }

        catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }

        catch (IOException e) {
            System.out.println("IO Exception: " + e.getMessage());
        }

        catch (MatrixMismatchException e) {
            System.out.println(e.getMessage());
        }
    }
}
