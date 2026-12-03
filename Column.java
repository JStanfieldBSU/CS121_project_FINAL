import java.util.*;

class Column extends Constraint{

  
  Column(){
    
  } // end constructor

  void iExist(){
    for (Slot slot : slots) {
      System.out.println(slot);
    } // end for
  } // end iExist
} // end Column
