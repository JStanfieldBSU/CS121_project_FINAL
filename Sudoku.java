import java.util.*;

public class Sudoku{
  Board sudokuBoard = new Board();
  
  public static void main(String[] args){
    Sudoku sudoku = new Sudoku();
    sudoku.sudokuBoard.init();
    sudoku.sudokuBoard.render();
    sudoku.start();
  } // end main
  
  void demonstrationMode(){
    boolean keepGoing = true;
    String menuText = "\nSelect your Mode!\n0) Quit\n1) Solve Demonstration\n2) Error Demonstration\n";
    Scanner userInterface = new Scanner(System.in);
    
    while(keepGoing){
      System.out.print(menuText);
      int input = userInterface.nextInt();
      if(input == 0){
        System.out.print("Quitting\n");
        keepGoing = false;
      } // end if
      else if(input == 1){
        keepGoing = false;
        sudokuBoard.demonstrateCheating();
        while(!sudokuBoard.isSolved){
          userInterface.reset();
          userInterface.nextLine();
          sudokuBoard.update();
        }
      } // end else if
      else if(input == 2){
        keepGoing = false;
        sudokuBoard.demonstrateError();
        sudokuBoard.update();
      } // end else if
      else if(input == 3){
        keepGoing = false;
        sudokuBoard.demonstrateSolve();
        while(!sudokuBoard.isSolved){
          userInterface.reset();
          userInterface.nextLine();
          sudokuBoard.update();
        } // end while
      } // end else if
    } // end while
    System.out.print("\n       \u001B[32mCONGRATULATIONS!\n       \u001B[1;31mA CHEATER IS YOU!\n\u001B[0m");
  } // end demonstrationMode
  
  void inputMode(){
    sudokuBoard.update();
  } // end inputMode
  
  public void start(){
    boolean keepGoing = true;
    String menuText = "\nSelect your Mode!\n0) Quit\n1) Input Mode\n2) Demonstation Mode\n";
    Scanner userInterface = new Scanner(System.in);
    
    while(keepGoing){
      System.out.print(menuText);
      int input = userInterface.nextInt();
      if(input == 0){
        System.out.print("Quitting\n");
        keepGoing = false;
      } // end if
      else if(input == 1){
        //System.out.print("Input Mode\n");
        keepGoing = false;
        inputMode();
      } // end else if
      else if(input == 2){
        //System.out.print("Demonstration Mode\n");
        keepGoing = false;
        demonstrationMode();
      } // end else if
    } // end while
  } // end start
} // end Sudoku