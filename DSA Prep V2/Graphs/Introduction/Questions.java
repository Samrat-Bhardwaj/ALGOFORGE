import java.util.ArrayList;
class Edge {
    int u;
    int v;
    int w;

    public Edge(int u, int v, int w){
        this.u = u; 
        this.v = v; 
        this.w = w; 
    }

    public String toString(){
        return "( " + this.u + " -> " + this.v + " with weight " + this.w + " )";
    }
}

class Main {

    public static void addEdge(ArrayList<Edge>[] graph, int u, int v, int w){
        graph[u].add(new Edge(u,v,w));
        graph[v].add(new Edge(v,u,w));
    }

    public static void displayGraph(ArrayList<Edge>[] graph){
        for(int i=0; i<graph.length; i++){
            System.out.print("Edges originating from " + i + " are: ");

            for(Edge e: graph[i]){
                System.out.print(e + ",");
            }

            System.out.println();
        }
    }

    // is there a path between source and destination
    public static boolean hasPath(ArrayList<Edge>[] graph, int src, int des){
        
    }




















    public static void main(String[] args){
        int totalVertex = 6;

        ArrayList<Edge>[] graph = new ArrayList[totalVertex];

        for(int i=0; i<graph.length; i++){
            graph[i] = new ArrayList<>();
        }

        addEdge(graph,0,1,2);
        addEdge(graph,1,2,3);
        addEdge(graph,1,3,11);
        addEdge(graph,3,4,8);
        addEdge(graph,3,5,4);
        addEdge(graph,4,5,7);

        displayGraph(graph);
    }
}