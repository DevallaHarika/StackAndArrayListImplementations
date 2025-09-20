package dsa;

public class StackAndArrayListImplementation {
    public static void main(String[] args) {
        System.out.println("---- Stack Operations ----");
        CietStack stack = new CietStack(5);

        System.out.println("Push 10: " + stack.push(10));
        System.out.println("Push 20: " + stack.push(20));
        System.out.println("Push 30: " + stack.push(30));

        System.out.println("Stack Size: " + stack.size());
        System.out.println("Search 20: " + stack.search(20));
        System.out.println("Search 40: " + stack.search(40));

        System.out.println("Pop: " + stack.pop());
        System.out.println("Stack Size after Pop: " + stack.size());
        System.out.println("Search 20 after Pop: " + stack.search(20));

        System.out.println("\n---- ArrayList Operations ----");
        CietArrayList list = new CietArrayList();

        System.out.println("Add 5: " + CietArrayList.add(5));
        System.out.println("Add 10: " + CietArrayList.add(10));
        System.out.println("Add 15: " + CietArrayList.add(15));
        System.out.println("Add at index 1 (20): " + CietArrayList.add(1, 20));

        System.out.println("Size: " + CietArrayList.size());
        System.out.println("Contains 10: " + CietArrayList.contains(10));
        System.out.println("Contains 100: " + CietArrayList.contains(100));

        System.out.println("Remove index 2: " + CietArrayList.remove(2));
        System.out.println("Size after remove: " + CietArrayList.size());
    }
}
