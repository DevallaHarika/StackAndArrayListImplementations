package dsa;

public class CietStack {
    static int[] a;
    static int top;
    static int n;

    public CietStack(int n) {
        this.n = n;
        a = new int[n];
        top = 0;
    }

    public boolean push(int x) {
        if (top == n) {
            return false;
        }
        a[top++] = x;
        return true;
    }

    public int pop() {
        if (top == 0) {
            return -1;
        }
        return a[--top];
    }

    public int size() {
        return top;
    }

    public boolean search(int x) {
        for (int i = 0; i < top; i++) {
            if (a[i] == x) {
                return true;
            }
        }
        return false;
    }
}