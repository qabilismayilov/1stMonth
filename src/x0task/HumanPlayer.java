package x0task;

import java.util.Scanner;

class HumanPlayer extends Player{


    public HumanPlayer(char marker) {
        super(marker);
    }

    @Override
    public void makeMove(char[] board, Scanner scanner) {
        super.makeMove(board, scanner);

        int position;
        while (true){
            System.out.println("Oyunçu " + super.getMarker() + ", 1-den 9-a qeder bir yer secin:");
            position = scanner.nextInt();

            if (position < 1 || position > 9){
                System.out.println("Yanlis reqem. 1 ile 9 arasinda reqem daxil edin.");
                continue;
            }
            if (board[position] == ' '){
                board[position] = getMarker();
                break;
            }
            else {
                System.out.println("Yanlış daxiletmə!");
            }
        }
    }
}
