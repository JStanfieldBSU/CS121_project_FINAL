# CS121_project_FINAL
Sudoku Solver

Expected Output
```
     a b c   d e f   g h i
   +-------+-------+-------+
1  | . . . | . . . | . . . |
2  | . . . | . . . | . . . |
3  | . . . | . . . | . . . |
   +-------+-------+-------+
4  | . . . | . . . | . . . |
5  | . . . | . . . | . . . |
6  | . . . | . . . | . . . |
   +-------+-------+-------+
7  | . . . | . . . | . . . |
8  | . . . | . . . | . . . |
9  | . . . | . . . | . . . |
   +-------+-------+-------+


(Input)
Select a Row 1
Select a Column A
What Number is in this Slot

Go to 17

Add another number or solve?

if add another number, repeat

Solve

figure out every possible number that can fit in the open slots

figure out which number can be placed in only one spot

press enter to perform next step and update the board
```

##Sudoku
```
class Sudoku
  ====================
    Board sudokuBoard
  ====================
    void main()
    void start()
    void solve()
  ====================
```

##Board
```
class Board
  ====================
    slots <Slot>
    columns Column[9]
    rows Row[9]
    boxes Box[9]
    boolean solved
  ====================
    void init()
    void render()
    void solve()
  ====================
```

##Constraint
```
abstract class Constraint
  ====================
    slots <Slot>
    missingNums <String>
    placedNums <String>
  ====================
    

  ====================
```

##Column
```
class Column
  ====================
    
  ====================
    
  ====================
```

##Row
```
class Row
  ====================
    
  ====================
    void render()
  ====================
```

##Box
```
class Box
  ====================
    
  ====================
    
  ====================
```

##Slot
```
class Slot
  ====================
    myColumn Column
    myRow Row
    myBox Box
    num String
    potentialNums <String>
    placed boolean
    placedByUser boolean
    placedBySolver boolean
  ====================
    Slot()
    render()
    getters and setters()
  ====================
```
