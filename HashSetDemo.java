import java.util.HashSet;

public class HashSetDemo {

    private HashSet<String> set;

    public HashSetDemo() {
        set = new HashSet<>();
    }

    // Add element
    public void addElement(String element) {
        if (set.add(element)) {
            System.out.println(element + " added.");
        } else {
            System.out.println(element + " is a duplicate and was not added.");
        }
    }

    // Check if element exists
    public void checkElement(String element) {
        if (set.contains(element)) {
            System.out.println(element + " exists in the HashSet.");
        } else {
            System.out.println(element + " does not exist in the HashSet.");
        }
    }

    // Remove element
    public void removeElement(String element) {
        if (set.remove(element)) {
            System.out.println(element + " removed.");
        } else {
            System.out.println(element + " not found.");
        }
    }

    // Display all elements
    public void displayElements() {
        System.out.println("HashSet Elements: " + set);
    }

    public static void main(String[] args) {
        HashSetDemo demo = new HashSetDemo();

        // Adding elements
        demo.addElement("Apple");
        demo.addElement("Banana");
        demo.addElement("Orange");
        demo.addElement("Apple");   // Duplicate
        demo.addElement("Banana");  // Duplicate

        // Display HashSet
        demo.displayElements();

        // Check elements
        demo.checkElement("Orange");
        demo.checkElement("Mango");

        // Remove elements
        demo.removeElement("Banana");
        demo.removeElement("Mango");

        // Display HashSet after removal
        demo.displayElements();
    }
}