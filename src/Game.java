public class Game {

    int[][] ticTacMatrix;
    public void insertMatrix(int[][] matrix){
        ticTacMatrix = matrix;


    }
    //resets the matrix
    public void resetGame(){
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                ticTacMatrix[i][j]=0;
            }
        }
    }
    //returns true if tie is detected, else returns false
    public Boolean checkForTie(){
        //checks if all squares are being used
        int count = 0;
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(ticTacMatrix[i][j]!=0){
                    count++;
                }
            }
        }
        return count == 9;
    }
    public int checkForPlayer(int player){
        if(player % 2 == 0){
            return 2;
        }
        else{
            return 1;
        }
    }

    //inputs player into the matrix with the number associated with them
    public void playerInput(int player, int x, int y){
        ticTacMatrix[x][y] = player;
    }

    public Boolean checkForInput(int x, int y){
        return ticTacMatrix[x][y] == 0;
    }
    public Boolean checkWin(int player){
        int playerTickCount = 0;
        //check for horizontal win
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(ticTacMatrix[i][j] == player){
                    playerTickCount++;
                }
            }
            if(playerTickCount == 3){
                return true;
            }
            playerTickCount = 0;
        }

        //check for vertical 3 in a row
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                if(ticTacMatrix[j][i]==player){
                    playerTickCount++;
                }
            }
            if(playerTickCount==3){
                return true;
            }
            playerTickCount=0;
        }
        //check for horizontal 3 in a row

        if(ticTacMatrix[0][0]==player && ticTacMatrix[1][1]==player && ticTacMatrix[2][2]==player){
            return true;
        }
        else return ticTacMatrix[0][2] == player && ticTacMatrix[1][1] == player && ticTacMatrix[2][0] == player;
    }
}
