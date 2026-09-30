import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        GraphIO graphIO = new GraphIO();
        ArrayList<Graph> graphsList = new ArrayList<>();
        for (int i = 0; i < args.length; i++) {
            Graph graph = graphIO.parseGraph(args[i]);
            if (graph != null) {
                graphsList.add(graph);
            }
        }
        Graph[] graphs = new Graph[graphsList.size()];
        for (int i = 0; i < graphsList.size(); i++) {
            graphs[i] = graphsList.get(i);
        }

        if (graphs.length > 0) {
            graphIO.toJSON("out.json", graphs);
        }
    }
}