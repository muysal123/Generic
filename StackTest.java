/**
 * Test class for the generic Stack implementation.
 * Demonstrates basic operations and exception handling.
 */
public class StackTest {
    /**
     * Entry point of the test application.
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        try {
            // --- Test 1: Number Stack ---
            System.out.println("--- Testing Number Stack ---");
            Stack<Integer> numberStack = new Stack<>(5);

            numberStack.push(10);
            numberStack.push(20);
            numberStack.push(30);

            System.out.println("Content: " + numberStack.list());
            System.out.println("Top element (peek): " + numberStack.peek());
            System.out.println("Removed element (pop): " + numberStack.pop());
            System.out.println("After pop: " + numberStack.list());
            System.out.println();

            // --- Test 2: Text Stack ---
            System.out.println("--- Testing Text Stack ---");
            Stack<String> textStack = new Stack<>(3);

            textStack.push("Hello");
            textStack.push("World");
            textStack.push("Java");

            System.out.println("Content: " + textStack.list());

            // --- Test 3: Error Case (Stack Full) ---
            System.out.println("\n--- Testing Error Message (Full) ---");
            textStack.push("Overflow");

        } catch (StackFullException e) {
            System.out.println("ERROR: " + e.getMessage());
        } catch (StackEmptyException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}