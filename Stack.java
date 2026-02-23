/**
 * Generic Stack implementation (LIFO) using an Object array and custom exceptions.
 * * @param <T> The type of elements in the stack.
 */
public class Stack<T> {
    private Object[] elemente;
    private int oberstesElement = -1;

    /**
     * Default constructor creating a stack with a capacity of 10.
     */
    public Stack() {
        this.elemente = new Object[10];
    }

    /**
     * Constructor to create a stack with a specific capacity.
     * @param groesse The maximum number of elements the stack can hold.
     */
    public Stack(int groesse) {
        this.elemente = new Object[groesse];
    }

    /**
     * Adds an element to the top of the stack.
     * @param wert The element to be added.
     * @throws StackFullException if the stack is already full.
     */
    public void push(T wert) throws StackFullException {
        if (oberstesElement >= elemente.length - 1) {
            throw new StackFullException("Stack ist voll! Element " + wert + " konnte nicht hinzugefügt werden.");
        }
        elemente[++oberstesElement] = wert;
    }

    /**
     * Removes and returns the top element of the stack.
     * @return The removed element.
     * @throws StackEmptyException if the stack is empty.
     */
    @SuppressWarnings("unchecked")
    public T pop() throws StackEmptyException {
        if (oberstesElement < 0) {
            throw new StackEmptyException("Stack ist leer! Pop nicht möglich.");
        }
        T wert = (T) elemente[oberstesElement];
        elemente[oberstesElement--] = null;
        return wert;
    }

    /**
     * Returns the top element without removing it.
     * @return The top element of the stack.
     * @throws StackEmptyException if the stack is empty.
     */
    @SuppressWarnings("unchecked")
    public T peek() throws StackEmptyException {
        if (oberstesElement < 0) {
            throw new StackEmptyException("Stack ist leer! Peek nicht möglich.");
        }
        return (T) elemente[oberstesElement];
    }

    /**
     * Lists all elements of the stack as a semicolon-separated string.
     * @return A string representation of the stack elements.
     */
    public String list() {
        StringBuilder ergebnis = new StringBuilder();
        for (int i = 0; i <= oberstesElement; i++) {
            ergebnis.append(elemente[i]);
            if (i < oberstesElement) {
                ergebnis.append(";");
            }
        }
        return ergebnis.toString();
    }
}