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

class Questions {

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
    public static boolean hasPath_rec(ArrayList<Edge>[] graph, int src, int des, boolean[] vis){
        if(src == des){
            return true;
        }

        vis[src] = true;
        boolean ans = false;

        for(Edge e: graph[src]){
            int nbr = e.v;

            if(vis[nbr] == false){
                ans = ans || hasPath_rec(graph,nbr,des,vis);
            }
        }

        return ans;
    }

    public static boolean hasPath(ArrayList<Edge>[] graph, int src, int des){
        int N = graph.length;

        boolean[] vis = new boolean[N];

        return hasPath_rec(graph,src,des,vis);
    }

    // All paths
    public static void printPaths_rec(ArrayList<Edge>[] graph, int src, int des, boolean[] vis, String psf){
        if(src == des){
            System.out.println(psf);
            return;
        }

        vis[src] = true;

        for(Edge e: graph[src]){
            int nbr = e.v;

            if(vis[nbr] == false){
                printPaths_rec(graph,nbr,des,vis,psf+"->"+nbr);
            }
        }

        vis[src] = false;
    }

    public static void printAllPaths(ArrayList<Edge>[] graph, int src, int des){
        int N = graph.length;

        boolean[] vis = new boolean[N];

        printPaths_rec(graph, src, des, vis, ""+src);
    }
























    public static void main(String[] args){
        int totalVertex = 6;

        ArrayList<Edge>[] graph = new ArrayList[totalVertex];

        for(int i=0; i<graph.length; i++){
            graph[i] = new ArrayList<>();
        }

        addEdge(graph,0,1,2);
        addEdge(graph,1,2,5);
        addEdge(graph,1,4,5);
        addEdge(graph,2,3,6);
        addEdge(graph,3,4,6);
        addEdge(graph,4,5,9);
        addEdge(graph,3,5,9);

        // System.out.println(hasPath(graph,1,3));
        printAllPaths(graph,0,5);
    }
}