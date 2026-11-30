public class hanoi {
    static int counter = 0;
    public static void main(String[] args){
        String[][] board = new String[8][3];
        int numDisks = (int)(8 * Math.random() + 1);
        int currentRow = 7;
        for (int row = 0; row < board.length; row++){
            for (int col = 0; col < 3; col++){
                board[row][col] = "0";
            }
        }
        int currow = board.length - 1; 
        for (int disk = numDisks; disk >= 1; disk--) {
           board[currow][0] = String.valueOf(disk);
           currow--;
        }
        /* board[1][0] = "1";
        board[2][0] = "2";
        board[3][0] = "3"; 
        board[4][0] = "4";
        board[5][0] = "5";
        board[6][0] = "6";
        board[7][0] = "7"; */
        hanoi(numDisks, 0, 1, 2, board); 
    }
    static String[][] hanoi(int num, int source, int destination, int auxiliary, String[][] board){
        
        if(num == 0){
            return board;
        }
           hanoi(num-1, source, auxiliary, destination, board);
            for(int r = 0; r < board.length; r++){
                if(Integer.parseInt(board[r][source]) > 0){
                    move(r, source, destination, board);
                    counter++;
                    vis(board);
                    System.out.println(counter);
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    break;
                }
            }
            hanoi(num - 1, auxiliary, destination, source, board);
            return board;
        }
        
    

    static String[][] move(int sourceRow, int sourceCol, int destinationCol, String[][] board){
        for(int row = 0; row < board.length; row++){
            if(Integer.parseInt(board[row][destinationCol]) > 0){
                if(Integer.parseInt(board[sourceRow][sourceCol]) < Integer.parseInt(board[row][destinationCol])){
                    board[row - 1][destinationCol] = board[sourceRow][sourceCol];
                    board[sourceRow][sourceCol] = "0";
            
                }
                return board;
            }
            
            
        }
        board[board.length - 1][destinationCol] = board[sourceRow][sourceCol];
            board[sourceRow][sourceCol] = "0";
            return board;

    }

    static void vis(String[][] board){
        int maxWidth = board.length - 1;
        for (int row = 0; row < board.length; row++){
            for(int column = 0; column < board[row].length; column++){
                int diskSize = Integer.parseInt(board[row][column]);
                String visual;
                
                if(diskSize == 0){
                    visual = "|";
                }
                else{
                    visual = "=".repeat(diskSize);
                }
                
                  int totalPadding = Math.max(0, maxWidth - visual.length());
                  int leftPad = totalPadding / 2;
                  int rightPad = totalPadding - leftPad;

                  System.out.print(" ".repeat(leftPad) + visual + " ".repeat(rightPad) + "   ");
                
            }
            System.out.println();
        }
        
        System.out.println();
        
            for (int row = 0; row < board.length; row++){
            for(int column = 0; column < board[row].length; column++){
                System.out.print(board[row][column] + " ");
            }
            System.out.println();
    }
}
}
