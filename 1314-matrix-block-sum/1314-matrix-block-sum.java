class Solution {
    public int[][] matrixBlockSum(int[][] mat, int k) {
        int r=mat.length;
        int c=mat[0].length;
        int[][] prefix=new int[r][c];

        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
               int top=i-1>=0?prefix[i-1][j]:0;
               int left=j-1>=0?prefix[i][j-1]:0;
               int corner=i-1>=0 && j-1>=0?prefix[i-1][j-1]:0;
                prefix[i][j]=top+left-corner+mat[i][j];
            }
        }

        int[][] answer=new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
              int r1=Math.max(0,i-k);
              int r2=Math.min(r-1,i+k);
              int c1=Math.max(0,j-k);
              int c2=Math.min(c-1,j+k); 
           
              int  top=r1-1>=0? prefix[r1-1][c2]:0;
              int  left=c1-1>=0?prefix[r2][c1-1]:0;
              int corner=r1-1>=0 && c1-1>=0 ? prefix[r1-1][c1-1]:0;

              answer[i][j]=prefix[r2][c2]-(top+left)+corner;
                
            }
        }
        return answer;
    }
}