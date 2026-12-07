# CS121_project_FINAL
# Sudoku Solver
Admittedly, this project might have been a bit ambitious. Especially since I was unable to finish it. I am sitting here at 2am lamenting not having the idea and starting sooner. It was fun to work on though, and I will likely finish it on my own time over winter break. Truly, thank you for the learning opportunity.

## Expected Output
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

### Sudoku
```
class Sudoku
  ====================
    Board sudokuBoard
  ====================
    void main()
    void start()
  ====================
```

```
Sudoku
  Main - Create a new sudoku, create a sudokuBoard from the Board class, call the init and render of the board, then call the start of Sudoku
  Start - Offer a menu to select the demonstration or input modes
```

### Board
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
    void slotsInit()
    void boxInit()
    void rowColInit()
    void render()
    void update()
    boolean solveStepper()
    void checkPlacements()
    void findAllMissing()
    void findAllPotential()
    boolean nakedSingleCheck()
    boolean hiddenSingleCheck()
    boolean nakedPairCheck()
    boolean validate()
    boolean isComplete()
    void clear()
  ====================
```

```
init - populates the arrays for rows, columns, and boxes. Then calls the other three inits
slotsInit - clears the slots vector just in case, then creates slots numbering 0-80 to represent the 9x9 grid of sudoku
boxesInit - there is a 3x3 grid of boxes on the sudoku board, each with 9 slots inside of it. It assigns the proper slots to the proper spots in the boxes.
rowColInit - similar to the boxes, each row and col has 9 slots in it, and this assigns those slots to the proper spaces in the vectors inside each object.
render - prints the current state of the board through help from the row class
update - calls clear(), render(), checkPlacements, and solveStepper. It is used by the loop in Sudoku
solveStepper - allows the sudoku to be stepped through by pressing the enter bar. Calls each check to make sure they do not collide and create an impossible scenario.
checkPlacements - calls findAllMissing and findAllPotential
findAllMissing - goes through each array, calling the findMissingNums() method of each object (which goes through and checks each slot to see what numbers are missing from the region)
findAllPotential - goes through each slot in the vector, seeing what possible numbers could fit there based on the constraints
nakedSingleCheck - goes through each slot in slots and calls isNakedSingle which checks if there is only one slot in the potentialNums vector. If true, place that number and return true
hiddenSingleCheck - goes through each constraint and calls findHiddenSingle which checks if there is only one slot in the array that could hold a certain number, if true it places that number
nakedPairCheck - goes through each constraint and calls findNakedPairs which checks if there are two slots that can only contain two certain numbers. if true, it removes those numbers from the other slots in the region.
validate - checks each constraint for a double of a number such as two 5s in the same row
isComplete - checks if each slot has its placed flag set to true. if so, it updates the solved flag of the board.
clear() - clears the terminal screen
```

### Constraint
```
abstract class Constraint
  ====================
    slots <Slot>
    missingNums <String>
    placedNums <String>
  ====================
    void findMissingNums()
    boolean findHiddenSingle()
    boolean findNakedPairs()
    boolean hasDuplicates()
    void printStatus()
  ====================
```

```
findMissingNums - clears missingNums and placedNums vector. Populates missingNums with 1-9. For each slot in slots, if it is placed, add its num to placedNums and remove its num from missingNums
findHiddenSingle - For each num in missingNums, check each slot in slots. if that slot isn't placed and contains the could be placed with the current checked number, add one to the counter and set it to a temporary variable. If by the end of the check, the counter has only been incremented once, that slot is the only slot in the region that could contain the currentNum, and must be a hidden single.
findNakedPairs - for each slot in the slots vector, check if it is placed or if it does not have exactly 2 potential numbers, if both are false, for each slot after the first we are checking, perform the same check as before. Again, if false, ensure the two pairs actually match, then compare against the rest of the slots in slots. if the current slot is slot a or b, or if it is already placed, move on. Otherwise, remove the value of the pair from the current notPair. do this for every slot.
hasDuplicates - goes through each slot in its vector, pushing the number to a temporary vector seen. if seen contains the same number at the slot being checked, it flags it as a duplicate.
printStatus - prints each placed number and missing number to the terminal
```

### Column
```
class Column
  ====================
    
  ====================
    Column()
  ====================
```

```
Column is essentially just a name to keep it clear to me which constraint it is. Likely could have an id variable used to print later, but probably unneccessary.
```

### Row
```
class Row
  ====================
    
  ====================
    Row()
    void render()
  ====================
```

```
Row is the only child of constraint that has a real purpose.
Render goes through each slot in its slots vector and properly formats it out to pair with Board's render method.
```

### Box
```
class Box
  ====================
    
  ====================
    Box()
  ====================
```

```
Box is essentially just a name to keep it clear to me which constraint it is. Likely could have an id variable used to print later, but probably unneccessary.
```

### Slot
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
    void findPotentialNums()
    void render()
    boolean isNakedSingle
    void placeUser(String placedNum)
    void placeSolver(String placedNum)
    void printStatus()
    getters and setters()
  ====================
```

```
Slot - initializes with the . character, and false on all its placed bools
findPotentialNums - if not placed, goes through each number 1-9 and if the row, column, and box it belongs to are missing that number, adds it to the potentialNums vector
render - returns num. Was going to be used to possibly highlight errors or the last placed number through text string color stuff
isNakedSingle - if there is exactly one number in potentialNums, returns true.
placeUser - is used to verify input from user to ensure it is 1-9, and then places that number in the slot. It was designed to be an 'immutable' number, like pen. Where the solver would not be able to overwrite it if it made a mistake or had to backtrack.
placeSolver - the opposite of placeUser, used to know which numbers were placed by the computer.
printStatus - debug tool. prints the column, row, and box the slot belongs to. As well as if it is placed, the number it is, and if it was placed by the computer or user. If it isn't placed, shows all potential numbers for the slot.
```