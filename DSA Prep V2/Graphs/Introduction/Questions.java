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

    // total number of connected components
    public static void dfs(int src, ArrayList<Edge>[] graph, boolean[] vis){
        vis[src] = true;

        for(Edge e: graph[src]){
            int nbr = e.v;

            if(!vis[nbr]){
                dfs(nbr,graph,vis);
            }
        }
    } 

    public static int getConnectedComponents(ArrayList<Edge>[] graph, int N){
        int numberOfConnectedComponents = 0;
        boolean[] vis = new boolean[N];

        for(int i=0; i<N; i++){
            if(vis[i] == false){
                dfs(i,graph,vis);

                numberOfConnectedComponents++;
            }
        }

        return numberOfConnectedComponents;
    }

    // Print all hamiltonian path and cycle starting from src
    public static boolean checkIfEdge(int a, int b, ArrayList<Edge>[] graph){
        for(Edge e: graph[a]){
            int nbr = e.v;

            if(nbr == b){
                return true;
            }
        }

        return false;
    }

    public static void traverseDFS(int src, int osrc, int edgesVisited, ArrayList<Edge>[] graph, boolean[] vis, int N, String psf){
        if(edgesVisited == N-1){
            if(checkIfEdge(src,osrc,graph)){
                System.out.println("Hamiltonian Cycle is: " + psf);
            } else {
                System.out.println("Hamiltonian Path is: " + psf);
            }
            return;
        }

        vis[src] = true;

        for(Edge e: graph[src]){
            int nbr = e.v;

            if(!vis[nbr]){
                traverseDFS(nbr, osrc, edgesVisited + 1, graph, vis, N, psf + "->" + nbr);
            }
        }

        vis[src] = false;
    }

    public static void printHamiltonianPaths(int src, ArrayList<Edge>[] graph, int N){
        boolean[] vis = new boolean[N];

        traverseDFS(src, src, 0, graph, vis, N, "" + src);
    }























    public static void main(String[] args){
        int totalVertex = 6;

        ArrayList<Edge>[] graph = new ArrayList[totalVertex];

        for(int i=0; i<graph.length; i++){
            graph[i] = new ArrayList<>();
        }

        // addEdge(graph,0,1,2);
        // addEdge(graph,1,2,5);
        // addEdge(graph,1,4,5);
        // addEdge(graph,2,3,6);
        // addEdge(graph,3,4,6);
        // addEdge(graph,4,5,9);
        // addEdge(graph,3,5,9);

        // System.out.println(hasPath(graph,1,3));
        // printAllPaths(graph,0,5);

        // for hamiltonian question
        addEdge(graph,0,1,0);
        addEdge(graph,0,2,0);
        addEdge(graph,1,3,0);
        addEdge(graph,2,3,0);
        addEdge(graph,2,4,0);
        addEdge(graph,4,6,0);
        // addEdge(graph,4,5,0);
        addEdge(graph,3,5,0);
        addEdge(graph,5,7,0);
        addEdge(graph,6,7,0);

        printHamiltonianPaths(0,graph,N);
    }
}