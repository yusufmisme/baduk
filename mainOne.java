import java.util.Scanner;
public class mainOne {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        board board1 = new board();
        boolean turn = true;
        while (board1.game()) {
            System.out.println(board1.printBoard());
            System.out.println("Black's points: "+board1.blackPoints);
            System.out.println("White's points: "+board1.whitePoints);
            if (turn){
                System.out.print("Black's turn: ");
                if (board1.play(turn, sc.nextLine())){}
                else{
                    System.out.println(board1.errorMsg);
                    turn=!turn;   
                }
                turn=!turn;   
        }
            else {
                System.out.print("White's turn: ");
                if (board1.play(turn, sc.nextLine())){}
                    else{
                        System.out.println(board1.errorMsg);
                        turn=!turn;   
                    }
                turn=!turn;   
            }
        }
        System.out.println("\nend of game! congrats\n"+board1.printBoard());
        sc.close();
    }
}
