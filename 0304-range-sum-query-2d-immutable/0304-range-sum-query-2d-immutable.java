class NumMatrix {
     private int[][] prefix;
    public NumMatrix(int[][] matrix) {
        int r=matrix.length;
        int c=matrix[0].length;
        prefix=new int[r][c];

        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                int top=i-1>=0?prefix[i-1][j]:0;
                int left=j-1>=0?prefix[i][j-1]:0;
                int corner=i-1>=0 && j-1>=0 ?prefix[i-1][j-1]:0;

                prefix[i][j]=top+left-corner+matrix[i][j];
            }
        }
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {
       int top=row1-1>=0?prefix[row1-1][col2]:0;
       int left=col1-1>=0?prefix[row2][col1-1]:0;   
       int corner=row1-1>=0 && col1-1>=0?prefix[row1-1][col1-1]:0;

       return prefix[row2][col2]-top-left+corner;
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */