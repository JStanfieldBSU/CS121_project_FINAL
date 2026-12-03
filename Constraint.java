import java.util.*;

abstract class Constraint{
  Vector<Slot> slots = new Vector<>();
  Vector<String> missingNums = new Vector<>();
  Vector<String> placedNums = new Vector<>();
  
  void findMissingNums(){
    missingNums.clear();
    placedNums.clear();

    for(int i = 1; i <= 9; i++){
      missingNums.add(String.valueOf(i));
    } // end for

    for(Slot slot : slots){
      if(slot.getPlaced()){
        placedNums.add(slot.getNum());
        missingNums.remove(slot.getNum());
      } // end if
    } // end for
  } // end findMissingNums
  
  boolean hasDuplicates(){
    Vector<String> seen = new Vector<>();
    
    for(Slot slot : slots){
      if(slot.getPlaced()){
        if(seen.contains(slot.getNum())){
          //slot.setNum("\u001B[1;31m" + slot.getNum() + "\u001B[0m");
          return true;
        } // end if
        seen.add(slot.getNum());
      } // end if
    } // end for
    return false;
  } // end hasDuplicates
  
  void printStatus(){
    System.out.print("\nPlaced Numbers: ");
    for(String num : placedNums){
      System.out.print(num + " ");
    } // end for
    
    System.out.print("\nMissing Numbers: ");
    for(String num : missingNums){
      System.out.print(num + " ");
    } // end for
  } // end printStatus
} // end Constraint
