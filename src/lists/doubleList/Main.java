package lists.doubleList;

class Main {
    public static void main(String[] args) {
        DoubleLinkedList people = new DoubleLinkedList();
        people.add("Tom");
        people.add("Lisa");
        people.add("Andreas");

        people.add(2, "Kati");
        System.out.println(people);

        System.out.println("Größe der Liste: " + people.size());
        System.out.println("Zweites Element zeigen: " + people.get(1));

        people.remove(2);
        System.out.println(people);
    }
}
