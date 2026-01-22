import java.util.Scanner;

class tictaclogic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[][] board = {{"-","-","-"},
                            {"-","-","-"},
                            {"-","-","-"}};

        Boolean playerX = false;
        int rowno,colno;
        char winner = '-';

        for(int i=0;i<9;i++)
        {
            for(int j=0;j<3;j++)
            {
                for(int k=0;k<3;k++)
                {
                     System.out.print(board[j][k] + "  ");
                }
                System.out.println();
            }
        System.out.println("where you to put your value");
        System.out.println("row number = ");
        rowno = sc.nextInt();
        System.out.println("column number = ");
        colno = sc.nextInt();

            

        if(i%2 == 0 && board[rowno-1][colno-1] == "-")
        {
            board[rowno-1][colno-1] = "X";
        }   
        else if(i%2 != 0 && board[rowno-1][colno-1] == "-")
        {
            board[rowno-1][colno-1] = "O";
        } 
        else
        {
            i--;
            System.out.println("The place is filled");
            continue;
        }

        for(int j=0;j<3;j++)
        {
            if(board[j][0] == "X" && board[j][1] == "X" && board[j][2] == "X")
            {
                winner = 'X';
                playerX = true;
                break;
            }

            if(board[j][0] == "O" && board[j][1] == "O" && board[j][2] == "O")
            {
                winner = 'O';
                playerX = true;
                break;
            }

            if(board[0][j] == "X" && board[1][j] == "X" && board[2][j] == "X")
            {
                winner = 'X';
                playerX = true;
                break;
            }

            if(board[0][j] == "O" && board[1][j] == "O" && board[2][j] == "O")
            {
                winner = 'O';
                playerX = true;
                break;
            }

        }
        if(playerX == true)
        {
            break;
        }

        if(board[0][0] == "O" && board[1][1] == "O" && board[2][2] == "O")
            {
                winner = 'O';
                playerX = true;
                break;
            }

        if(board[0][0] == "X" && board[1][1] == "X" && board[2][2] == "X")
            {
                winner = 'X';
                playerX = true;
                break;
            }

        if(board[0][2] == "O" && board[1][1] == "O" && board[2][0] == "O")
            {
                winner = 'O';
                playerX = true;
                break;
            }

        if(board[0][2] == "X" && board[1][1] == "X" && board[2][0] == "X")
            {
                winner = 'X';
                playerX = true;
                break;
            }

    }

    for(int j=0;j<3;j++)
            {
                for(int k=0;k<3;k++)
                {
                     System.out.print(board[j][k] + "  ");
                }
                System.out.println();
            }
    
    if(playerX ==true)
    {
        System.out.println("Winner is "+ winner);
    }
    else{
        System.out.println("Tie");
    }
}
}
