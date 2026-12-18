class Questions {
    // Leetcode 994 (Rotting oranges)
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        LinkedList<Integer> que = new LinkedList<>();
        int[][] dirs = {{0,1},{0,-1},{1,0},{-1,0}};

        int freshOranges = 0;

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(grid[i][j] == 1){
                    freshOranges++;
                } else if(grid[i][j] == 2){
                    que.add(i*m + j); // multisource BFS
                }
            }
        }

        if(freshOranges == 0) return 0;

        int level = 0;
        while(que.size() > 0){
            int size = que.size();

            while(size-- > 0){
                int cell = que.removeFirst();
                int row = cell/m;
                int col = cell%m;

                for(int[] dir: dirs){
                    int nRow = row + dir[0];
                    int nCol = col + dir[1];

                    if(nRow >= 0 && nRow < n && nCol >=0 && nCol < m && grid[nRow][nCol] == 1){
                        freshOranges--;
                        if(freshOranges == 0){
                            return level + 1;
                        }

                        grid[nRow][nCol] = 2; // converting freshOrange to rotten

                        que.add(nRow*m + nCol);
                    }
                }
            }

            level++;
        }

        return -1; // freshOranges !=0        
    }

    // Rotting oranges but marking when removing 
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        LinkedList<Integer> que = new LinkedList<>();
        int[][] dirs = {{0,1},{0,-1},{1,0},{-1,0}};

        int freshOranges = 0;

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(grid[i][j] == 1){
                    freshOranges++;
                } else if(grid[i][j] == 2){
                    que.add(i*m + j);
                }
            }
        }

        if(freshOranges == 0) return 0;

        int level = 0;
        while(que.size() > 0){
            int size = que.size();

            while(size-- > 0){
                int cell = que.removeFirst();
                int row = cell/m;
                int col = cell%m;

                if(grid[row][col] == 1){ // visited mark when removing 
                    freshOranges--;
                    grid[row][col] = 2;
                }

                if(freshOranges == 0) return level;

                for(int[] dir: dirs){
                    int nRow = row + dir[0];
                    int nCol = col + dir[1];

                    if(nRow >= 0 && nRow < n && nCol >=0 && nCol < m && grid[nRow][nCol] == 1){
                        que.add(nRow*m + nCol);
                    }
                }
            }

            level++;
        }

        return -1; // freshOranges !=0        
    }

    // Leetcode 1162
    public int maxDistance(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        LinkedList<Integer> que = new LinkedList<>();
        int[][] dirs = {{0,1},{-1,0},{1,0},{0,-1}};

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(grid[i][j] == 1){
                    que.addLast(i*m + j);
                }
            }
        }

        // no water or land cell
        if(que.size() == n*m || que.size() == 0) return -1;

        int dis = 0;

        while(que.size() > 0){
            int size = que.size();

            while(size-- > 0){
                int cell = que.removeFirst();

                int row = cell/m;
                int col = cell%m;

                for(int[] dir: dirs){
                    int nRow = row + dir[0];
                    int nCol = col + dir[1];

                    if(nRow >=0 && nRow < n && nCol >=0 && nCol < m && grid[nRow][nCol] == 0){
                        grid[nRow][nCol] = 1;
                        que.addLast(nRow*m + nCol);
                    }
                }
            }
            dis++;
        }
        
        return dis - 1;
    }

    // Leetcode 542 (0-1 Matrix)
    public int[][] updateMatrix(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;

        int[][] ans = new int[n][m];

        LinkedList<Integer> que = new LinkedList<>();
        int[][] dirs = {{0,1},{0,-1},{1,0},{-1,0}};

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(mat[i][j] == 0){
                    que.addLast(i*m + j);
                }
            }
        }

        int dis = 0;
        while(que.size() > 0){
            int size = que.size();

            while(size-- > 0){
                int cell = que.removeFirst();

                int row = cell / m;
                int col = cell % m;

                for(int[] dir: dirs){
                    int nRow = row + dir[0];
                    int nCol = col + dir[1];

                    if(nRow >=0 && nRow < n && nCol >=0 && nCol < m && mat[nRow][nCol] == 1){
                        ans[nRow][nCol] = dis + 1;
                        mat[nRow][nCol] = 0;
                        que.addLast(nRow*m + nCol);
                    }
                }
            }

            dis++;
        }

        return ans;
    }

    // Leetcode 1091 (Shortest binary path from 0,0 to n-1,n-1) ===============================
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;

        int[][] dirs = {{0,1},{0,-1},{-1,0},{1,0},{1,1},{1,-1},{-1,1},{-1,-1}};
        LinkedList<Integer> que = new LinkedList<>();

        if(grid[0][0] == 0){
            que.addLast(0);
            grid[0][0] = 1; // marking visited at insertion time
        }
        
        int dis = 1; // dis is number of 0's visited

        while(que.size() > 0){
            int size = que.size();

            while(size-- > 0){
                int idx = que.removeFirst();

                int i = idx/n;
                int j = idx%n;

                if(i == n-1 && j== n-1) return dis;

                for(int[] dir: dirs){
                    int x = i + dir[0];
                    int y = j + dir[1];

                    if(x>=0 && y>=0 && x<n && y<n && grid[x][y] == 0){
                        que.addLast(x*n + y);
                        grid[x][y] = 2;

                        // if(x == n-1 && y == n-1) return dis+1; //destination reached
                    }
                }
            }
            dis++;
        }

        return -1;
    }

    // Walls and gates (https://www.lintcode.com/problem/663/) ==============================
    public void wallsAndGates(int[][] rooms){
        int n = rooms.length;
        int m = rooms[0].length;
        int INF = Integer.MAX_VALUE;

        int[][] dirs = {{0,1},{0,-1},{-1,0},{1,0}};
        LinkedList<Integer> que = new LinkedList<>();

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(rooms[i][j] == 0){ // adding all gates
                    que.addLast(i*m + j);
                }
            }
        }

        int dis = 0;
        while(que.size() > 0){
            int size = que.size();

            while(size-- > 0){
                int idx = que.removeFirst();

                int i = idx/m;
                int j = idx%m;

                for(int[] dir: dirs){
                    int x = i + dir[0];
                    int y = j + dir[1];

                    if(x>=0 && y>=0 && x<n && y<m && rooms[x][y] == INF){
                        que.addLast(x*m + y);
                        rooms[x][y] = dis+1; // setting ans and marking visited (removing inf) as well
                    }
                }
            }
            dis++;
        }
    }

    // Kahn's Algorithm =====================================================================
    // Is topological sort possible (Leetcode 207)
    public ArrayList<Integer>[] makeGraph(int N, int[][] edges){
        ArrayList<Integer>[] graph = new ArrayList[N];

        for(int i=0; i<N; i++){
            graph[i] = new ArrayList<>();
        }

        for(int[] edge: edges){
            int u = edge[0];
            int v = edge[1];

            graph[u].add(v);
        }

        return graph;
    }
        
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<Integer>[] graph = makeGraph(numCourses,prerequisites);

        int[] indegree = new int[numCourses];

        for(int u=0; u<numCourses; u++){
            for(int v: graph[u]){
                indegree[v]++;
            }
        }

        LinkedList<Integer> que = new LinkedList<>();
        ArrayList<Integer> topologicalOrder = new ArrayList<>();

        for(int i=0; i<numCourses; i++){
            if(indegree[i] == 0){
                que.addLast(i);
            }
        }

        while(que.size() > 0){
            int u = que.removeFirst();

            topologicalOrder.add(u);

            for(int v: graph[u]){
                indegree[v]--;

                if(indegree[v] == 0){ // all the U for this V (u->v) is added in the answer
                    que.addLast(v);
                }
            }
        }

        if(topologicalOrder.size() != numCourses){
            return false;
        }

        return true;
    }

    // Leetcode 208 using Kahn's algorithm ===========================
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<Integer>[] graph = new ArrayList[numCourses];
        int[] indegree = new int[numCourses];

        for(int i=0; i<numCourses; i++){
            graph[i] = new ArrayList<>();
        }

        for(int[] edge: prerequisites){
            int u = edge[1];
            int v = edge[0];

            indegree[v]++;
            graph[u].add(v);
        }

        LinkedList<Integer> que = new LinkedList<>();
        ArrayList<Integer> topologicalOrder = new ArrayList<>();

        for(int i=0; i<numCourses; i++){
            if(indegree[i] == 0){
                que.addLast(i);
            }
        }

        while(que.size() > 0){
            int u = que.removeFirst();
            topologicalOrder.add(u);

            for(int v: graph[u]){
                indegree[v]--;

                if(indegree[v] == 0){
                    que.addLast(v);
                }
            }
        }

        if(topologicalOrder.size() != numCourses){
            return new int[]{}; // no order possible
        }

        return topologicalOrder.stream().mapToInt(i -> i).toArray();
    }

    // Leetcode 329 (Longest Increasing Path) ==============================
    public int longestIncreasingPath(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;

        int[][] dirs = {{0,1},{0,-1},{1,0},{-1,0}};
        int[][] indegree = new int[n][m];
        LinkedList<Integer> que = new LinkedList<>();

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){

                int smallerNbrElements = 0;

                for(int[] dir: dirs){
                    int x = i + dir[0];
                    int y = j + dir[1];

                    if(x>=0 && y>=0 && x<n && y<m && matrix[i][j] > matrix[x][y]){
                        smallerNbrElements++;
                    }
                }

                indegree[i][j] = smallerNbrElements;
                if(indegree[i][j] == 0){
                    que.addLast(i*m + j);
                }
            }
        }

        int length = 1;

        while(que.size() > 0){
            int size = que.size();

            while(size-- > 0){
                int cell = que.removeFirst();

                int i = cell/m;
                int j = cell%m;

                for(int[] dir: dirs){
                    int x = i + dir[0];
                    int y = j + dir[1];

                    if(x>=0 && y>=0 && x<n && y<m && matrix[i][j] < matrix[x][y]){
                        indegree[x][y]--;
                        if(indegree[x][y] == 0){
                            que.addLast(x*m+y);
                        }
                    }
                }
            }

            length++;
        }

        return length - 1;
    }

    // ================================= BIPARTITE GRAPH ==========================================

    // all acyclic and even length cycle graph are bipartite 
    // we need to check if we have any odd length cycle in the graph 

    // Leetcode 785 ===========
    public boolean checkIfOddCycle(int[][] graph, int[] vis, int src){
        LinkedList<Integer> que = new LinkedList<>();

        int color = 0;
        que.addLast(src);

        while(que.size() > 0){
            int size = que.size();

            while(size-- > 0){
                int vtx = que.removeFirst();

                if(vis[vtx] != -1 && vis[vtx] != color){ // already visited with some other color -> odd length cycle
                    return true;
                }

                vis[vtx] = color;

                for(int nbr: graph[vtx]){
                    if(vis[nbr] == -1){
                        que.addLast(nbr);
                    }
                }
            }

            color = (color+1)%2;
        }

        return false;
    }

    public boolean isBipartite(int[][] graph) {
        int N = graph.length;
        int[] vis = new int[N];

        Arrays.fill(vis, -1); // vector<int> vis(n,-1);

        for(int i=0; i<N; i++){
            if(vis[i] == -1){
                if(checkIfOddCycle(graph,vis,i)) return false;
            }
        }

        return true;
    }

    // Leetcode 886 (Possible bipartition) =======================================================
    class Solution {
        public ArrayList<Integer>[] makeGraph(int N, int[][] edges){
            ArrayList<Integer>[] graph = new ArrayList[N];

            for(int i=0; i<N; i++){
                graph[i] = new ArrayList<>();
            }

            for(int[] edge: edges){
                int u = edge[0] - 1; // 1 base indexing
                int v = edge[1] - 1;

                graph[u].add(v);
                graph[v].add(u);
            }

            return graph;
        }

        public boolean checkIfOddCycle(ArrayList<Integer>[] graph, int[] vis, int src){
            LinkedList<Integer> que = new LinkedList<>();

            int color = 0;
            que.addLast(src);

            while(que.size() > 0){
                int size = que.size();

                while(size-- > 0){
                    int vtx = que.removeFirst();

                    if(vis[vtx] != -1 && vis[vtx] != color){ // already visited with some other color -> odd length cycle
                        return true;
                    }

                    vis[vtx] = color;

                    for(int nbr: graph[vtx]){
                        if(vis[nbr] == -1){
                            que.addLast(nbr);
                        }
                    }
                }

                color = (color+1)%2;
            }

            return false;
        }

        public boolean possibleBipartition(int n, int[][] dislikes) {
            ArrayList<Integer>[] graph = makeGraph(n, dislikes);

            int[] vis = new int[n];

            Arrays.fill(vis, -1); // vector<int> vis(n,-1);

            for(int i=0; i<n; i++){
                if(vis[i] == -1){
                    if(checkIfOddCycle(graph,vis,i)) return false;
                }
            }

            return true;
        }
    }
}
