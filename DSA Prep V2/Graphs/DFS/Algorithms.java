import java.util.ArrayList;
import java.util.Collections;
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

class Algorithms {

    public static void addEdge(ArrayList<Edge>[] graph, int u, int v, int w){
        graph[u].add(new Edge(u,v,w));
        // graph[v].add(new Edge(v,u,w));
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

    // for graphs where no cycle is gurranteed
    public static void topo_dfs(int src, ArrayList<Edge>[] graph, ArrayList<Integer> order, boolean[] vis){
        vis[src] = true;

        for(Edge e: graph[src]){
            int nbr = e.v;

            if(vis[nbr] == false){
                topo_dfs(nbr,graph,order,vis);
            }
        }

        order.add(src);
    }

    public static ArrayList<Integer> findTopologicalOrder(int N, ArrayList<Edge>[] graph){
        ArrayList<Integer> order = new ArrayList<>();
        
        boolean[] vis = new boolean[N];

        for(int i=0; i<N; i++){
            if(vis[i] == false){
                topo_dfs(i,graph,order,vis);
            }
        }

        Collections.reverse(order);
        return order;
    }

    // for generic graph
    public static boolean topo_dfs_isCycle(int src, ArrayList<Edge>[] graph, ArrayList<Integer> order, int[] vis){
        vis[src] = 1;

        for(Edge e: graph[src]){
            int nbr = e.v;

            if(vis[nbr] == 1){ // nbr is part of current path, there is a cycle
                return true;
            } else if(vis[nbr] == 2){
                continue;
            } else {
                if(topo_dfs_isCycle(nbr,graph,order,vis)){
                    return true;
                }
            }
        }

        order.add(src);
        vis[src] = 2; // src is being removed from current path

        return false;
    }

    public static ArrayList<Integer> findTopologicalOrder_generic(int N, ArrayList<Edge>[] graph){
        ArrayList<Integer> order = new ArrayList<>();
        
        int[] vis = new int[N];

        for(int i=0; i<N; i++){
            if(vis[i] == 0){
                if(topo_dfs_isCycle(i,graph,order,vis)){
                    System.out.println("There is no topological order possible!!");
                    return new ArrayList<>();
                }
            }
        }

        Collections.reverse(order);
        return order;
    }

























    public static void main(String[] args){
        int totalVertex = 4;

        ArrayList<Edge>[] graph = new ArrayList[totalVertex];

        for(int i=0; i<graph.length; i++){
            graph[i] = new ArrayList<>();
        }

        // addEdge(graph,5,11,2);
        // addEdge(graph,7,11,3);
        // addEdge(graph,7,8,3);
        // addEdge(graph,3,8,11);
        // addEdge(graph,3,10,11);
        // addEdge(graph,11,2,8);
        // addEdge(graph,11,9,4);
        // addEdge(graph,11,10,7);
        // addEdge(graph,8,9,7);
        // displayGraph(graph);

        addEdge(graph,0,1,4);
        addEdge(graph,1,2,4);
        addEdge(graph,2,3,4);
        addEdge(graph,3,0,4);

        System.out.println(findTopologicalOrder_generic(totalVertex, graph));
    }
}