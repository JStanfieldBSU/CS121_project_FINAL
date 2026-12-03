import java.util.*;

public class Sudoku{
  Board sudokuBoard = new Board();
  
  public void main(String[] args) {
    sudokuBoard.init();
    sudokuBoard.render();
    start();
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
        //System.out.print("Input Mode\n");
        keepGoing = false;
        clear();
        sudokuBoard.demonstrateSolve();
        sudokuBoard.render();
      } // end else if
      else if(input == 2){
        //System.out.print("Demonstration Mode\n");
        keepGoing = false;
        clear();
        sudokuBoard.demonstrateError();
        sudokuBoard.render();
      } // end else if
    } // end while
  } // end demonstrationMode
  
  void inputMode(){
    clear();
    sudokuBoard.render();
  } // end inputMode
  
  void clear(){
    System.out.print("\033[H\033[2J");
    System.out.flush();
  } // end clear
  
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
