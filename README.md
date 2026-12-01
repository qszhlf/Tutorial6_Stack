# Tutorial 6 - Stack Data Structure

## Section B: Java Programming

Matric Number: A223533  
Language: Java  
IDE: Visual Studio Code

| Question | Java file | Purpose |
|---|---|---|
| 17 | InfixPostfixConverter.java | Convert infix to postfix notation |
| 18 | PostfixMachine.java | Evaluate a postfix expression |
| 19 | BalanceSymbolChecker.java | Check matching parentheses and square brackets |
| 20 | BalanceHTMLTags.java | Check matching p, b, i and u tags |
| 21 | UndoEditor.java | Add words, undo and display history |

## How to run

Install a Java JDK (8 or later) and the Extension Pack for Java in VS Code.
Open this folder in VS Code. Open a Java file and select Run Java, or compile
and run using the terminal. For example:

```sh
javac InfixPostfixConverter.java
java InfixPostfixConverter
```

Repeat with the other class names as required. Each class has its own main method.

## Sample tests

| Question | Input | Output |
|---|---|---|
| 17 | `3 + 4 * 5` | `3 4 5 * +` |
| 18 | `4 2 3 * + ;` | `10` |
| 19 | `( 4 + ( 2 * 3 ) ) ;` | `Balance` |
| 20 | `<p> hello <b> world </b> </ p>` | `Balance` |

For Question 21, enter these words (one per line or separated by spaces):

```text
Today UNDO UNDO I am writing a Java program that show Undo simulation UNDO UNDO EXIT
```

Expected output:

```text
Nothing to undo.
Final sentence:
I am writing a Java program
Undo history:
Today show simulation that
```

The undo history is printed in chronological order of removal. The supplied
question's sample appears to reverse the final two removed words; the program
uses LIFO stack behavior, removing simulation before that.

## Stack operations

- push: add an element to the top of the stack.
- pop: remove the top element.
- peek: view the top element.
- isEmpty: check whether the stack is empty.
- LIFO: Last In, First Out.
