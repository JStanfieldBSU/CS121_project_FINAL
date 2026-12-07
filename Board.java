import java.util.*;

class Board{

  Vector<Slot> slots = new Vector<>();
  Column[] columns = new Column[9];
  Row[] rows = new Row[9];
  Box[] boxes = new Box[9];
  boolean isSolved = false;

  void init(){
    for (int a = 0; a < 9; a++){
	  this.columns[a] = new Column();
	  this.rows[a] = new Row();
	  this.boxes[a] = new Box();
	  } // end for
	
	slotsInit();
	boxInit();
	rowColInit();
  } // end init

  void slotsInit(){
    slots.clear();
    for(int slotInit = 0; slotInit < 81; slotInit++){
	    slots.add(new Slot());
	  } // end for
  } // end slotsInit
  
  void boxInit(){
    for(int boxRow = 0; boxRow < 3; boxRow++){
      for(int boxColumn = 0; boxColumn < 3; boxColumn++){
        int currentBox = boxRow * 3 + boxColumn;
        
        for(int row = 0; row < 3; row++){
          for(int column = 0; column < 3; column++){
            int currentSlot = (boxRow * 3 + row) * 9 + (boxColumn * 3 + column);
            
            boxes[currentBox].slots.add(slots.get(currentSlot));
            slots.get(currentSlot).setMyBox(boxes[currentBox]);
          } // end for
        } // end for
      } // end for
    } // end for
  } // end boxInit
  
  void rowColInit(){
    int currentSlot = 0;
    for(int currentRow = 0; currentRow < 9; currentRow++) {
	    for(int currentColumn = 0; currentColumn < 9; currentColumn++) {
		    columns[currentColumn].slots.add(slots.get(currentSlot));
		    rows[currentRow].slots.add(slots.get(currentSlot));
		
		    slots.get(currentSlot).setMyColumn(columns[currentColumn]);
		    slots.get(currentSlot).setMyRow(rows[currentRow]);
		
		    currentSlot++;
	    } // end for
	  } // end for
  } // end rowColInit

  void render(){
    System.out.println("         Sudoku Solver\n");
    System.out.println("     a b c   d e f   g h i");
	System.out.println("   +-------+-------+-------+");

	for(int i = 0; i < 9; i++) {
	  System.out.print(i+1);
	  rows[i].render();
	  if((i+1) % 3 == 0) {
	    System.out.println("   +-------+-------+-------+");
	  } // end if
	} // end for
  } // end render

  void update(){
    clear();
    render();
    checkPlacements();
    solveStepper();
  }

  boolean solveStepper(){
    if(!validate()){
      System.out.println("Puzzle does not appear solvable in the state that I have found");
      isSolved = true;
      return false;
    }
    if(isComplete()){
      isSolved = true;
      return true;
    }
    if(nakedSingleCheck()){
      return true;
    }
    if(hiddenSingleCheck()){
      return true;
    }
    
    if(nakedPairCheck()){
      return false;
    }
    
    return false;
  }

  void checkPlacements(){
    findAllMissing();
    findAllPotential();
  }

  void findAllMissing(){
    for(int a = 0; a < 9; a++){
      this.columns[a].findMissingNums();
	  this.rows[a].findMissingNums();
	  this.boxes[a].findMissingNums();
    } // end for
  } // end findAllMissing
    
  void findAllPotential(){
    for(Slot currentSlot : slots){
      currentSlot.findPotentialNums();
    } // end for
  } // end findAllPotential

  boolean nakedSingleCheck(){
    for(Slot currentSlot : slots){
      if(currentSlot.isNakedSingle()){
        // System.out.println("Placing " + currentSlot.potentialNums.get(0) + " at " + currentSlot.getMyColumn() + " " + currentSlot.getMyRow() + " " + currentSlot.getMyBox());
        currentSlot.placeSolver(currentSlot.potentialNums.get(0));
        return true;
      }
    } // end for
    return false;
  } // end nakedSingleCheck

  boolean hiddenSingleCheck(){
    for(int a = 0; a < 9; a++){
      if(this.columns[a].findHiddenSingle()){
        return true;
      }
	  if(this.rows[a].findHiddenSingle()){
        return true;
      }
	  if(this.boxes[a].findHiddenSingle()){
        return true;
      }
    } // end for
    return false;
  } // end hiddenSingleCheck

  boolean nakedPairCheck(){
    for(int a = 0; a < 9; a++){
      if(columns[a].findNakedPairs()){
        return true;
      } // end if
      if(rows[a].findNakedPairs()){
        return true;
      } // end if
      if(boxes[a].findNakedPairs()){
        return true;
      } // end if
    } // end for
    return false;
  } // end nakedPairCheck

  boolean validate(){
    boolean errorTrack = false;
    for(int a = 0; a < 9; a++){
      if(this.columns[a].hasDuplicates()){
	    System.out.println("\nDuplicate Detected in column " + a);
	    errorTrack = true;
	  } // end if
	  if(this.rows[a].hasDuplicates()){
	    System.out.println("\nDuplicate Detected in row " + a);
	    errorTrack = true;
	  } // end if
	  if(this.boxes[a].hasDuplicates()){
	    System.out.println("\nDuplicate Detected in box " + a);
	    errorTrack = true;
	  } // end if
    } // end for
    if(errorTrack){
	  return false;
	}
	return true;
  } // end validate

  boolean isComplete(){
    for(Slot slot : slots){
      if(!slot.getPlaced()){
        return false;
      } // end if
    } // end for
    return true;
  } // end isComplete


  // demonstrateCheating is a specific sudoku puzzle that I found that could be solved by my current algorithm
  void demonstrateCheating(){
	slots.get(6).placeUser("2");
    slots.get(7).placeUser("5");
	slots.get(11).placeUser("8");
	slots.get(13).placeUser("9");
	slots.get(14).placeUser("6");
	slots.get(20).placeUser("3");
	slots.get(26).placeUser("4");
	slots.get(30).placeUser("1");
	slots.get(31).placeUser("6");
	slots.get(33).placeUser("3");
	slots.get(35).placeUser("5");
	slots.get(37).placeUser("7");
	slots.get(38).placeUser("5");
	slots.get(41).placeUser("8");
	slots.get(45).placeUser("4");
	slots.get(57).placeUser("7");
	slots.get(61).placeUser("3");
	slots.get(64).placeUser("4");
	slots.get(66).placeUser("2");
	slots.get(69).placeUser("9");
	slots.get(71).placeUser("6");
	slots.get(72).placeUser("5");
	slots.get(77).placeUser("9");
	slots.get(78).placeUser("1");
  } // end demonstrateCheating

  void demonstrateSolve(){
    slots.get(0).placeUser("1");
    slots.get(4).placeUser("8");
    slots.get(8).placeUser("9");
    slots.get(10).placeUser("5");
    slots.get(12).placeUser("6");
    slots.get(14).placeUser("1");
    slots.get(16).placeUser("2");
    slots.get(21).placeUser("5");
    slots.get(23).placeUser("3");
    slots.get(28).placeUser("9");
    slots.get(29).placeUser("6");
    slots.get(30).placeUser("1");
    slots.get(32).placeUser("4");
    slots.get(33).placeUser("8");
    slots.get(34).placeUser("3");
    slots.get(36).placeUser("3");
    slots.get(40).placeUser("6");
    slots.get(44).placeUser("5");
    slots.get(46).placeUser("1");
    slots.get(47).placeUser("5");
    slots.get(48).placeUser("9");
    slots.get(50).placeUser("8");
    slots.get(51).placeUser("4");
    slots.get(52).placeUser("6");
    slots.get(57).placeUser("7");
    slots.get(59).placeUser("5");
    slots.get(64).placeUser("8");
    slots.get(66).placeUser("3");
    slots.get(68).placeUser("9");
    slots.get(70).placeUser("7");
    slots.get(72).placeUser("5");
    slots.get(76).placeUser("1");
    slots.get(80).placeUser("3");
    render();
//    test();
	} // end demonstrate
	
	void demonstrateError() {
    slots.get(0).placeUser("1");
    slots.get(4).placeUser("8");
    slots.get(8).placeUser("9");
    slots.get(10).placeUser("5");
    slots.get(12).placeUser("6");
    slots.get(14).placeUser("1");
    slots.get(16).placeUser("2");
    slots.get(21).placeUser("5");
    slots.get(23).placeUser("3");
    slots.get(28).placeUser("9");
    slots.get(29).placeUser("6");
    slots.get(30).placeUser("1");
    slots.get(32).placeUser("4");
    slots.get(33).placeUser("8");
    slots.get(34).placeUser("3");
    slots.get(36).placeUser("3");
    slots.get(40).placeUser("6");
    slots.get(44).placeUser("5");
    slots.get(46).placeUser("1");
    slots.get(47).placeUser("5");
    slots.get(48).placeUser("9");
    slots.get(50).placeUser("8");
    slots.get(51).placeUser("4");
    slots.get(52).placeUser("6");
    slots.get(57).placeUser("7");
    slots.get(59).placeUser("5");
    slots.get(64).placeUser("8");
    slots.get(66).placeUser("3");
    slots.get(68).placeUser("9");
    slots.get(70).placeUser("7");
    slots.get(72).placeUser("5");
    slots.get(76).placeUser("1");
    slots.get(79).placeUser("3");
    slots.get(80).placeUser("3");
    render();
//    test();
  } // end demonstrate

    void test(){
      for(int a = 0; a < 9; a++){
        System.out.print("\n\nColumn " + a);
	      this.columns[a].printStatus();
	      System.out.print("\n\nRow " + a);
	      this.rows[a].printStatus();
	      System.out.print("\n\nBox " + a);
	      this.boxes[a].printStatus();
        } // end for
      System.out.print("\n");
      //for(Slot currentSlot : slots){
      //  currentSlot.printStatus();
      //} // end for
/*      for(int a = 0; a < 9; a++){
	    this.columns[a].iExist();
	    this.rows[a].iExist();
	    this.boxes[a].iExist();
      } // end for */
    } // end test
    
  void clear(){
    System.out.print("\033[H\033[2J");
    System.out.flush();
  } // end clear
} // end Board