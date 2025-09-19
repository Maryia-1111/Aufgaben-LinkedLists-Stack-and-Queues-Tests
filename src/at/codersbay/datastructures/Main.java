package at.codersbay.datastructures;
public class Main {

    public static void main(String[] args) {
        IntStack stack = new IntStack();

        System.out.println("Push 5, 10, 15:");
        stack.push(5);
        stack.push(10);
        stack.push(15);
        stack.printStack(); // [5, 10, 15]

        System.out.println(stack.size());

        System.out.println("\nPeek:");// gibt das letzte Element des Stacks zurück
        System.out.println(stack.peek());// 15

        System.out.println("\nPop:");//gibt das letzte Element des Stacks zurück und entfernt dieses vom Stack
        System.out.println(stack.pop());// 15
        stack.printStack();// [5, 10]

        System.out.println("\nPop(2):");
        int[] result = stack.pop(2);// [10, 5]Array zum löschen
        for (int num : result) {
            System.out.print(num + " ");
        }

        System.out.println("\n\nStack danach:");
        stack.printStack();// []

        System.out.println("\nPop auf leerem Stack:");
        stack.pop(); // Fehler
    }
}

