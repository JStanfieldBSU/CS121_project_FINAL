Sudoku: Sudoku.class
	java Sudoku

Sudoku.class: Sudoku.java Board.class
	javac -g Sudoku.java

Board.class: Board.java Constraint.class Column.class Row.class Box.class Slot.class
	javac -g Board.java

Slot.class: Slot.java Constraint.class Column.class Row.class Box.class
	javac -g Slot.java

Box.class: Box.java Constraint.class Slot.class
	javac -g Box.java

Row.class: Row.java Constraint.class Slot.class
	javac -g Row.java

Column.class: Column.java Constraint.class Slot.class
	javac -g Column.java

Constraint.class: Constraint.java Slot.class
	javac -g Constraint.java

clean:
	rm *.class
