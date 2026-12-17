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
}