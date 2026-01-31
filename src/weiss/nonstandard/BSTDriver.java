package weiss.nonstandard;

import java.util.Scanner;

public class BSTDriver {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        boolean quit = false;

        while (!quit) {
            printMenu();
            System.out.print("Enter choice: ");
            String choice = in.nextLine().trim();

            switch (choice) {
                case "1": // Insert
                    System.out.print("Enter integer to insert: ");
                    try {
                        int val = Integer.parseInt(in.nextLine().trim());
                        bst.insert(val);
                        System.out.println("Inserted " + val);
                    } catch (Exception e) {
                        System.out.println("Invalid number.");
                    }
                    break;

                case "2": // Find (contains)
                    System.out.print("Enter integer to find: ");
                    try {
                        int val = Integer.parseInt(in.nextLine().trim());
                        System.out.println(bst.find(val) != null ? "Found." : "Not found.");
                    } catch (Exception e) {
                        System.out.println("Invalid number.");
                    }
                    break;

                case "3": // Remove
                    System.out.print("Enter integer to remove: ");
                    try {
                        int val = Integer.parseInt(in.nextLine().trim());
                        bst.remove(val);
                        System.out.println("Remove attempted for " + val);
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "4": // RemoveMin
                    try {
                        bst.removeMin();
                        System.out.println("Removed minimum.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "5": // FindMin
                    try {
                        System.out.println("Min = " + bst.findMin());
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "6": // FindMax
                    try {
                        System.out.println("Max = " + bst.findMax());
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "7": // FindKth
                    System.out.print("Enter k (1-indexed): ");
                    try {
                        int k = Integer.parseInt(in.nextLine().trim());
                        System.out.println("k-th smallest = " + bst.findKth(k));
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "8": // Print (Figure 18.6 using '*')
                    System.out.println("Tree (each level adds '*'):");
                    bst.printTreeWithStars();
                    break;

                case "9": // IsEmpty
                    System.out.println(bst.isEmpty() ? "Tree is empty." : "Tree is NOT empty.");
                    break;

                case "10": // MakeEmpty
                    bst.makeEmpty();
                    System.out.println("Tree cleared.");
                    break;

                default: // Quit
                    quit = true;
                    System.out.println("Goodbye.");
                    break;
            }
            System.out.println();
        }

        in.close();
    }

    private static void printMenu() {
        System.out.println ("========== BST MENU ==========\n");
        System.out.println ("1) Insert");
        System.out.println ("2) Find (contains)");
        System.out.println ("3) Remove");
        System.out.println ("4) RemoveMin");
        System.out.println ("5) FindMin");
        System.out.println ("6) FindMax");
        System.out.println ("7) FindKth (k-th smallest)");
        System.out.println ("8) Print tree (Figure 18.6 style with '*')");
        System.out.println ("9) IsEmpty");
        System.out.println ("10) MakeEmpty\n");
        System.out.println ("Any other key) Quit");
        System.out.println ("==============================");
    }
}
