package Stack;

public class StackOps2 {
    int arr[] = new int[5];
    int top = 0;

    public void push(int data) {
        if (top == arr.length) {
            System.out.println("Stack is Full");
            return;
        }

        arr[top] = data;
        top++;
    }

    public static void main(String[] args) {
        StackOps2 st = new StackOps2();

        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
    }
}