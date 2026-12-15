import java.util.ArrayList;
import java.util.LinkedList;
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

class Introduction {

    public static void addEdge(ArrayList<Edge>[] graph, int u, int v, int w){
        graph[u].add(new Edge(u,v,w));
        graph[v].add(new Edge(v,u,w));
    }

    // BFS 1 (mark visited when removing)
    public static void BFS1(ArrayList<Edge>[] graph, int src){
        int n = graph.length;

        boolean[] vis = new boolean[n];
        LinkedList<Integer> que = new LinkedList<>();

        que.add(src);
        boolean isCycle = false;
        int level = 0;

        while(que.size() > 0){
            int size = que.size();
            System.out.print("Vertex at distance " + level + " -> ");

            while(size-- > 0){
                int vtx = que.removeFirst();
                System.out.print(vtx + ",");

                if(vis[vtx] == true){
                    isCycle = true;
                    continue;
                }

                vis[vtx] = true;

                for(Edge e: graph[vtx]){
                    int nbr = e.v;
                    if(vis[nbr] == false){
                        que.add(nbr);
                    }
                }
            }

            level++;
            System.out.println();
        }

        if(isCycle){
            System.out.println("There is cycle in the graph");
        }
    }

    // BFS 2 (mark visited when inserting in queue)
    public static void BFS2(ArrayList<Edge>[] graph, int src){
        int n = graph.length;

        boolean[] vis = new boolean[n];
        LinkedList<Integer> que = new LinkedList<>();

        que.add(src);
        vis[src] = true;
        int level = 0;

        while(que.size() > 0){
            int size = que.size();
            System.out.print("Vertex at distance " + level + " -> ");

            while(size-- > 0){
                int vtx = que.removeFirst();
                System.out.print(vtx + ",");

                for(Edge e: graph[vtx]){
                    int nbr = e.v;
                    if(vis[nbr] == false){
                        que.add(nbr);
                        vis[nbr] = true;
                    }
                } 
            }
            level++;
            System.out.println();
        }
    }



    public static void main(String[] args){
        int totalVertex = 8;

        ArrayList<Edge>[] graph = new ArrayList[totalVertex];

        for(int i=0; i<graph.length; i++){
            graph[i] = new ArrayList<>();
        }

        addEdge(graph,0,1,2);
        addEdge(graph,1,2,3);
        addEdge(graph,1,4,11);
        addEdge(graph,2,3,8);
        addEdge(graph,3,4,4);
        addEdge(graph,3,5,7);
        addEdge(graph,5,6,7);
        addEdge(graph,6,7,7);
        addEdge(graph,5,7,7);

        // displayGraph(graph);
        BFS2(graph,0);
    }
}