package x0task;

import java.util.Scanner;

public class Player implements IPlayer {

     private char marker;


     public Player (char marker){
         this.marker = marker;
     }


     public char getMarker(){
         return marker;
     }


      @Override
      public void makeMove() {
          System.out.println("Player makes move");
      }

      public void makeMove (char[] board, Scanner scanner){

      }
  }
