public class BoardRules {
     private static final int[][] DIRS = {{0,1},{1,0},{1,1},{-1,1}};
     public static boolean hasFour(int[][] g,int tok) {
         int rows = g.length, cols = g[0].length;
         for (int[] d : DIRS)
             for (int r = 0; r < rows; r++)
                 for (int c = 0; c < cols; c++) {
                     int r3 = r + 3 * d[0], c3 = c + 3 * d[1];
                     if (r3 >= 0 && r3 < rows && c3 >= 0 && c3 < cols && g[r][c] == tok && g[r + d[0]][c + d[1]] == tok && g[r + 2 * d[0]][c + 2 * d[1]] == tok && g[r3][c3] == tok)
                         return true;


                 }
         return false;
     }
     public static boolean isFull(int[][] g){
         for(int c = 0; c < g[0].length; c++)
             if(g[0][c] == 0)
                 return false;
                      return true;



     }
}
