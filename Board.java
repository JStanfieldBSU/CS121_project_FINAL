import java.util.*;

class Board{

  Vector<Slot> slots = new Vector<>();
  Column[] columns = new Column[9];
  Row[] rows = new Row[9];
  Box[] boxes = new Box[9];
  boolean isSolved = false;

  void init() {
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

	void render() {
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

	void demonstrateSolve() {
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
	  findAllMissing();
	  findAllPotential();
	  validate();
    //test();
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
	  findAllMissing();
	  findAllPotential();
	  validate();
    //test();
	} // end demonstrate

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

    void validate(){
      for(int a = 0; a < 9; a++){
	      if(this.columns[a].hasDuplicates()){
	        System.out.println("\nDuplicate Detected in column " + a);
	      } // end if
	      if(this.rows[a].hasDuplicates()){
	        System.out.println("\nDuplicate Detected in row " + a);
	      } // end if
	      if(this.boxes[a].hasDuplicates()){
	      System.out.println("\nDuplicate Detected in box " + a);
	      } // end if
      } // end for
    } // end validate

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
      for(Slot currentSlot : slots){
        currentSlot.printStatus();
      } // end for
/*      for(int a = 0; a < 9; a++){
	    this.columns[a].iExist();
	    this.rows[a].iExist();
	    this.boxes[a].iExist();
      } // end for */
    } // end test
} // end Board
