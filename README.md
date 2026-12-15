# Assignment 11 - Refactoring

Solutions for all 6 refactoring exercises from `LabRefactorTasks.zip`. All unit tests pass after refactoring.

## Exercise 1 - Matcher (`src/ex1`)

### Identified code smells
- **Long Method & Comments**: `match()` did three separate jobs (clipping values, checking array lengths, comparing entries within delta) and used inline comments to separate each step.
- **Unexpected side effect (mutating input)**: the original loop modified the `actual` array in place whenever a value exceeded `clipLimit`. It also clipped `actual` before checking if `actual.length != expected.length`, which did unnecessary work and still mutated the caller's array even when returning `false`.
- **Dead / redundant code**: the empty default constructor `public Matcher() {}` did nothing that Java does not already provide.

### Refactoring techniques applied
- **Reorder checks (Guard Clause)**: moved the `actual.length != expected.length` check to the top of `match()` so mismatches return immediately.
- **Extract Method**: extracted `withinDelta()` and `clip()` from `match()`. This makes each step self-explanatory and removes the need for the inline comments.
- **Remove side effect**: `clip()` returns `Math.min(value, clipLimit)` instead of overwriting elements in `actual`, so the input array stays untouched.
- **Remove Dead Code**: deleted the empty constructor.
- Also cleaned up `MatcherTest` (`assertFalse` instead of `assertTrue(!...)`) and added a check confirming `actual` is not modified.

---

## Exercise 2 - Configuration (`src/ex2`)

### Identified code smells
- **Duplicated Code**: reading a property, checking for `null`, parsing it as an `int`, checking `<= 0`, and checking `% interval != 0` was copy-pasted three times inside `load()`.
- **Long Method & Reused Temp Variables**: `load()` was 40 lines long and reused the same `valueString` and `value` local variables across all three blocks.
- **Public Fields**: `interval`, `duration`, and `departure` were `public`, exposing internal state directly without encapsulation.
- **Bug in error handling**: `Integer.parseInt()` threw an unchecked `NumberFormatException` instead of `ConfigurationException` on non-numeric values. Also, if validation failed halfway through `load()`, earlier fields were already overwritten.

### Refactoring techniques applied
- **Extract Method**: pulled the repeated parsing and validation logic into `readPositiveInt()` and `readMultipleOfInterval()`.
- **Encapsulate Field**: made `interval`, `duration`, and `departure` private and added getters (`getInterval()`, `getDuration()`, `getDeparture()`).
- **Bug fix**: wrapped `Integer.parseInt()` in a `try/catch` for `NumberFormatException` and rethrew it as `ConfigurationException`. Loaded values are stored in local variables first and assigned to fields only after all checks pass.
- Updated `ConfigurationTest` to use the getters, replaced the deprecated `StringBufferInputStream` with `StringReader`, and added a test for missing and non-numeric values.

---

## Exercise 3 - Expression (`src/ex3`)

### Identified code smells
- **Switch Statements**: `evaluate()` used a `switch` on `char op` to decide how to compute the result. Adding any new operator meant editing the same `switch` statement.
- **Primitive Obsession / Type Code**: `char op` (`'c'`, `'+'`, `'-'`, `'*'`, `'/'`) was used as a type tag to distinguish constants from binary operations.
- **Temporary / Unused Fields**: a constant expression never used `left` or `right`, while a binary expression never used `constant`.

### Refactoring techniques applied
- **Replace Type Code with Subclasses** and **Replace Conditional with Polymorphism**: converted `Expression` into an abstract class with an abstract `evaluate()` method, and created dedicated subclasses (`ConstantExpression`, `AddExpression`, `SubtractExpression`, `MultiplyExpression`, `DivideExpression`).
- **Extract Superclass / Pull Up Field**: introduced an abstract `BinaryExpression` superclass holding `left` and `right` so the four binary operator classes do not duplicate those fields and constructor logic.
- Updated `ExpressionTest` to instantiate the new expression classes.

---

## Exercise 4 - Person and Clients (`src/ex4`)

### Identified code smells
- **Data Class**: `Person` only stored three public fields (`last`, `first`, `middle`) and had no methods of its own.
- **Feature Envy**: `Client1`, `Client2`, `Client3`, and `Client4` all reached into `Person`'s fields directly to build formatted name strings.
- **Duplicated Code**: `Client2`, `Client3`, and `Client4` all implemented the exact same `"last, first middle"` formatting logic in slightly different ways.
- **Public Fields**: `Person` exposed its fields publicly instead of encapsulating them.

### Refactoring techniques applied
- **Encapsulate Field**: changed `last`, `first`, and `middle` in `Person` to `private final` and added getters.
- **Move Method**: moved the name formatting behavior into `Person` as `getFullName()`, `formatLastFirst()`, and an overridden `toString()`.
- Simplified `Client1` through `Client4` to delegate to `Person` instead of building strings themselves. `PersonClientsTest` passes without any changes.

---

## Exercise 5 - CsvWriter (`src/ex5`)

### Identified code smells
- **Divergent Change**: `CsvWriter` mixed two unrelated responsibilities: CSV formatting rules (commas, quoting, escaping double quotes) and writing output directly to `System.out`. Changing either the CSV format or the output target required modifying the same class.
- **Hardcoded dependency on `System.out`**: because every method called `System.out.print` / `println` directly, `CsvWriter` could not write to files or buffers, and `CsvWriterTest` could not assert anything (it just printed to stdout and kept the expected result in comments).

### Refactoring techniques applied
- **Extract Class**: separated CSV formatting logic into a new `CsvFormatter` class (`formatLine()`, `formatField()`, `needsQuoting()`, `formatQuoted()`). Simplified quote escaping using `String.replace("\"", "\"\"")` instead of a manual character-by-character loop.
- **Dependency Injection (Parameterize Constructor)**: refactored `CsvWriter` to accept a `Writer` / `PrintWriter` in its constructor (keeping a no-arg constructor that defaults to `System.out`).
- Updated `CsvWriterTest` to pass a `StringWriter` to `CsvWriter` and assert the actual output against the expected CSV lines.

---

## Exercise 6 - TicTacToe (`src/ex6`)

### Identified code smells
- **Public Mutable Field**: `public StringBuffer board` exposed internal state directly and used the older synchronized `StringBuffer` class even though `makeMove()` treats game states as immutable.
- **Duplicated Code & Comments**: `winner()` repeated the same 3-cell check four separate times (rows, columns, and two diagonals) with comments explaining each section.
- **Magic Numbers / Literals**: `9`, `3`, `-1`, and `'-'` were hardcoded throughout the class.
- **Long Method**: `suggestMove()` combined two distinct steps (searching for an immediate winning move and picking the first empty cell) in one method.
- **Leaky helper constructor**: the 3-argument constructor `TicTacToe(String, int, char)` was only used internally by `makeMove()`.

### Refactoring techniques applied
- **Encapsulate Field**: replaced `public StringBuffer board` with `private final String board` and removed the unnecessary 3-argument constructor (building the next board inside `makeMove()` with `StringBuilder`).
- **Replace Magic Number with Symbolic Constant**: extracted `EMPTY`, `NO_MOVE`, `BOARD_SIZE`, and `WINNING_LINES`.
- **Extract Method**: extracted `isWinningLine()`, `isEmpty()`, `findWinningMove()`, and `findFirstEmptyPosition()`. Replacing the four separate checks in `winner()` with a loop over `WINNING_LINES` removed all duplication and comments.
