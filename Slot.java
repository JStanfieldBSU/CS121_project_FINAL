import java.util.*;

class Slot{
  Column myColumn;
  Row myRow;
  Box myBox;
  String num;
  Vector<String> potentialNums = new Vector<>();
  boolean placed;
  boolean placedBySolver;
  boolean placedByUser;
  
  Slot(){
    this.num = ".";
    this.placed = false;
    this.placedBySolver = false;
    this.placedByUser = false;
  } // end default constructor
  
  void findPotentialNums(){
    potentialNums.clear();
    if(!placed){
      for(int i = 1; i <= 9; i++){
        String potentialNum = String.valueOf(i);

        if(myRow.missingNums.contains(potentialNum) && myColumn.missingNums.contains(potentialNum) && myBox.missingNums.contains(potentialNum)){ 
          potentialNums.add(potentialNum);
        } // end if
      } // end for
    } // end if
  } // end findPotentialNums
  
  boolean hasNakedSingle(){
    return potentialNums.size() == 1;
  } // end hasNakedSingle
  
  String nakedSingleCheck(){
    if(hasNakedSingle()){
      return potentialNums.get(0);
    } // end if
    return null;
  } // end nakedSingleCheck
  
  String render(){
    return num;
  } // end render
  
  void placeUser(String placedNum){
    if(placedNum.matches("[1-9]")){
      this.setNum(placedNum);
      this.setPlaced(true);
      this.setPlacedByUser(true);
    } // end if
  } // end placeUser
  
  void placeSolver(String placedNum){
    if(!placed && potentialNums.contains(placedNum)){
      this.setNum(placedNum);
      this.setPlaced(true);
      this.setPlacedBySolver(true);
    } // end if
  } // end placeSolver

  void printStatus(){
    System.out.println("\nColumn : " + this.getMyColumn() + "\nRow: " + this.getMyRow() + "\nBox: " + this.getMyBox());
    if(placed){
      System.out.println("\nPlaced Number: " + this.num);
      if(placedByUser){
        System.out.println("Confirmed Slot");
      } // end if
      else{
        System.out.println("Solver Placed Slot");
      } // end else
    } // end if 
    else{
      System.out.println("\nPotential Numbers for this Slot: " + potentialNums);
    } // end else
  } // end printStatus

  String getNum(){
    return num;
  } // end getNum
    
  void setNum(String newNum){
    this.num = newNum;
  } // end setNum
    
  boolean getPlaced(){
    return this.placed;
  } // end getPlaced
  
  void setPlaced(boolean isPlaced){
    this.placed = isPlaced;
  } // setPlaced
  
  boolean getPlacedBySolver(){
    return this.placedBySolver;
  } // end getPlacedBySolver
  
  void setPlacedBySolver(boolean isPlaced){
    this.placedBySolver = isPlaced;
  } // end setPlacedBySolver
  
  boolean getPlacedByUser(){
    return this.placedByUser;
  } // end getPlacedByUser
  
  void setPlacedByUser(boolean isPlaced){
    this.placedByUser = isPlaced;
  } // end setPlacedByUser
  
  Column getMyColumn(){
    return this.myColumn;
  } // end getMyColumn
  
  void setMyColumn(Column thatColumn){
    this.myColumn = thatColumn;
  } // end setMyColumn
  
  Row getMyRow(){
    return this.myRow;
  } // end getMyRow
  
  void setMyRow(Row thatRow){
    this.myRow = thatRow;
  } // end setMyRow
  
  Box getMyBox(){
    return this.myBox;
  } // end getMyBox
  
  void setMyBox(Box thatBox){
    this.myBox = thatBox;
  } // end setMyBox
} // end Slot
