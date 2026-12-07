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
  
  boolean findHiddenSingle(){
    for(String currentNum : missingNums){
      Slot possibleSlot = null;
      int counter = 0;
      
      for(Slot slot : slots){
        if(!slot.getPlaced() && slot.potentialNums.contains(currentNum)){
          counter++;
          possibleSlot = slot;
        } // end if
      } // end for
      if(counter == 1){
        possibleSlot.placeSolver(currentNum);
        return true;
      }
    }
    return false;
  } // end findHiddenSingle
  
  boolean findNakedPairs(){
    for(int i = 0; i < slots.size(); i++){
      Slot pairA = slots.get(i);
      
      if(pairA.getPlaced() || pairA.potentialNums.size() != 2){
        continue;
      } // end if
      
      for(int j = i + 1; j < slots.size(); j++){
        boolean changed = false;
        Slot pairB = slots.get(j);
        
        if(pairB.getPlaced() || pairB.potentialNums.size() != 2){
          continue;
        } // end if
        
        if(!pairA.potentialNums.equals(pairB.potentialNums)){
          continue;
        } // end if
        
        for(Slot notPair : slots){
          if(notPair == pairA || notPair == pairB || notPair.getPlaced()){
            continue;
          } // end if
          
          if(notPair.potentialNums.removeAll(pairA.potentialNums)){
            changed = true;
          } // end if
        } // end for
        
        if(changed){
          return true;
        }
      } // end for
    } // end for
    
    return false;
  } // end findNakedPairs
  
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