import java.util.Arrays;

public class Torre {

    private int element;
    private final int size;
    private int top;
    private final int[] stack;

    public Torre(int size) {
        this.size = size;
        this.top = -1;
        this.stack = new int[size];
    }

    public int getSize() {
        return size;
    }

    public int getElement() {
        return element;
    }

    public int[] getElements() {
        return Arrays.copyOfRange(stack, 0, top + 1);
    }

    public int[] getStack() {
        return stack;
    }

    public Integer quantity() {
        return this.top + 1;
    }

    public Boolean isFull() {
        return this.top == this.size - 1;
    }

    public Boolean isEmpty() {
        return this.quantity() == 0;
    }

    public Boolean isGreaterThanTop(int value) {
        return value > this.stack[this.top];
    }

    public boolean push(int value) {
        if (!this.isFull() || !this.isGreaterThanTop(value)) {
            this.top += 1;
            this.stack[this.top] = value;
            return true;
        } else {
            return false;
        }
    }

    public Boolean pop() {
        if (this.isEmpty()) {
            return false;
        }

        this.element = this.stack[this.top];
        this.top--;
        return true;
    }

    @Override
    public String toString() {
        return Arrays.toString(this.getElements());
    }
}