import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class TicTacToe {
    static  String[] board;
    static  String turn;


    static  String checkWinner()
    {
        for(int i=0;i<8;i++)
        {
            String line = null;
            switch (i)
            {
                case 0:
                    line = board[0]+board[1]+board[2];
                    break;
                case 1:
                    line = board[3]+board[4]+board[5];
                    break;
                case 2:
                    line = board[6]+board[7]+board[8];
                    break;
                case 3:
                    line = board[0]+board[3]+board[6];
                    break;
                case 4:
                    line = board[1]+board[4]+board[7];
                    break;
                case 5:
                    line = board[2]+board[5]+board[8];
                    break;
                case 6:
                    line = board[0]+board[4]+board[8];
                    break;
                case 7:
                    line = board[2]+board[4]+board[6];
                    break;

            }
            if(line.equals("XXX"))
            {
                return "X";
            }
            else if(line.equals("OOO"))
            {
                return "O";
            }
        }


        for(int i =0;i<9;i++)
        {
            if(Arrays.asList(board).contains(String.valueOf(i)))
                break;
            else if(i == 8) {
                return "draw";
            }

        }

        System.out.println("its "+turn+" turn, enter  a slot to fill:");
        return null;
    }

    static  void printBoard()
    {
        System.out.println("Board");
        System.out.println("|---|---|---|");
        System.out.println("| "+ board[0] +" | "+ board[1]+ " | "+ board[2] +" |" );
        System.out.println("|---|---|---|");
        System.out.println("| " +board[3]+ " | " +board[4]+ " | " + board[5]+" |");
        System.out.println("|---|---|---|");
        System.out.println("| " +board[6]+ " | " +board[7]+ " | " + board[8]+" |");
        System.out.println("|---|---|---|");
    }


    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        board = new String[9];
        turn = "X";
        String winner = null;

        for(int i=0;i<9;i++)
        {
            board[i] = String.valueOf(i+1);
        }

        System.out.println("Welcome to Tic-Tac-Toe");
        printBoard();
        System.out.println("first x will start");
        System.out.println("Please enter a number between 1 and 9");

        while(winner == null)
        {

            int in = input.nextInt();

            if(!((in > 0) && (in <= 9)))
            {
                System.out.println("invaild input, re-enter a number between 1 and 9");
                continue;
            }

            try
            {
                if(board[in-1].equals(String.valueOf(in)))
                {
                    board[in-1]= String.valueOf(turn);
                    turn  = (turn.equals("X")) ? "O" : "X";
                    printBoard();
                    winner = checkWinner();
                }
                else
                {
                    System.out.println("it is occupied please try  another cell");
                }
            }
            catch (InputMismatchException e)
            {
                System.out.println("it is occupied please try  another cell");
                input.nextLine();
            }
        }


        // winner

        if(winner.equalsIgnoreCase("draw"))
        {
            System.out.println("Draw");
        }
        else
        {
            System.out.println("Congartualtions "+winner+" has won the game");
        }


        input.close();
    }

}
