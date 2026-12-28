package task1;

public class Main1 {
    public static void main(String[] args) {

        NumberStack stack = new NumberStack();

        stack.push(1);
        stack.push(2);
        stack.push(3);

        stack.set(0, 99);

        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
    }
}
