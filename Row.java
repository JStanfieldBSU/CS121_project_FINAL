import java.util.*;

class Row extends Constraint{

  Row(){
      
  } // end constructor

  void render(){
    System.out.println("  | " + slots.get(0).render() + " " + slots.get(1).render() + " " + slots.get(2).render() + " | " + slots.get(3).render() + " " + slots.get(4).render() + " " + slots.get(5).render() + " | " + slots.get(6).render() + " " + slots.get(7).render() + " " + slots.get(8).render() + " | ");
  } // end render
} // end Row
