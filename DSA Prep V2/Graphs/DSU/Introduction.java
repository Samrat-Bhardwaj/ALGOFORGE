class Introduction {
    public static int findPar(int u, int[] par){
        if(par[u] == u){
            return u;
        }

        return par[u] = findPar(par[u], par);
    }

    public static void merge(int p1, int p2, int[] par, int[] size){
        if(size[p1] > size[p2]){
            par[p2] = p1;
            size[p1] += size[p2];
            // rank[p1]++;
        } else {
            par[p1] = p2;
            size[p2] += size[p1];
            // rank[p2]++;
        }
    }

    public static int[] mergeSimilarVertex(int n, int[][] similarVertex){
        int[] par = new int[n];
        int[] size = new int[n];
        
        for(int i=0; i<n; i++){
            par[i] = i;
            size[i] = 1;
        }

        for(int[] similar: similarVertex){
            int u = similar[0];
            int v = similar[1];

            int p1 = findPar(u, par);
            int p2 = findPar(v, par);

            if(p1 != p2){
                merge(p1,p2,par,size);
            }
        }

        return par;
    }

    public static boolean isSameGroup(int u, int v, int[] par){
        int p1 = findPar(u, par);
        int p2 = findPar(v, par);

        return p1 == p2;
    }

    public static void main(String[] args){
        int n = 10;
        int[][] similarVertex = {{0,4},{2,7},{1,9},{5,8},{1,8},{7,3},{3,1}};

        int[] par = mergeSimilarVertex(n, similarVertex);

        System.out.println(isSameGroup(7,5,par));
        System.out.println(isSameGroup(7,4,par));
    }
}