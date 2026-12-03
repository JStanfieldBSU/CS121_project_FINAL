import java.util.*;

class Box extends Constraint{
  
  Box(){
      
  } // end Box
  
  void iExist(){
    for (Slot slot : slots) {
      System.out.println(slot);
    } // end for
  } // end iExist
} // end Box
