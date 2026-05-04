class Solution {
  static boolean isValid(char[][] board,int row,int col,char c)
    {
        for(int i=0;i<9;i++)
        {   // row checking
           if(board[row][i]==c) return false;
            
             // col checking
           if(board[i][col]==c) return false;

        }
          int start_i = row/3 * 3;
         int start_j = col/3 * 3;


         for(int i=0;i<3;i++)
        { 
             for(int  j=0;j<3;j++)
        {   
               if(board[start_i+i][start_j+j]==c) return false;
        }

        }



        return true;
    }
    public boolean isValidSudoku(char[][] board) {
        
            for(int i=0;i<9;i++)
        {
            for(int j=0;j<9;j++)
            {
                if(board[i][j]!='.'){
                  
                 char c=board[i][j];

                 board[i][j]='.';

                 if(!isValid(board,i,j,c)) return false;
                      board[i][j]=c;

                }

            }
        }
        return true;
    }

}
