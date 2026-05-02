class Pair{
    int row;
    int col;
    int dis;

    public Pair(int row, int col, int dis){
        this.row = row;
        this.col = col;
        this.dis = dis;
    }
}

class Solution {

    int[] drs = {-1,0,1,0};
    int[] dcs = {0,1,0,-1};

    public void islandsAndTreasure(int[][] grid) {
        // Multi-Source BFS

        int n = grid.length;
        int m = grid[0].length;
        Queue<Pair> q = new LinkedList<>();
        System.out.println(Integer.MAX_VALUE);
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == 0){
                    q.add(new Pair(i,j,0));
                }
            }
        }

        while(!q.isEmpty()){
            Pair pair = q.remove();
            int row = pair.row;
            int col = pair.col;
            int dis = pair.dis;

            for(int i = 0; i < 4; i++){
                int newRow = row + drs[i];
                int newCol = col + dcs[i];

                if(newRow >= 0 && newRow < n && newCol >= 0 && newCol < m && grid[newRow][newCol] != 0){
                    int newDis = 1 + dis;

                    if(newDis < grid[newRow][newCol]){
                        grid[newRow][newCol] = newDis;
                        q.add(new Pair(newRow,newCol,newDis));
                    }
                }
            }

        }
    }
}
