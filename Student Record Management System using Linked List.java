import java.util.Scanner;

public class StudentLinkedList {

    static Node head = null;

    static void addStudent(int id, String name) {
        Node newNode = new Node(id, name);

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
        System.out.println("Student added successfully");
    }

    static void displayStudents() {
        if (head == null) {
            System.out.println("No students found");
            return;
        }

        Node temp = head;
        while (temp != null) {
            System.out.println("ID: " + temp.id + ", Name: " + temp.name);
            temp = temp.next;
        }
    }

    static void searchStudent(int id) {
        Node temp = head;
        while (temp != null) {
            if (temp.id == id) {
                System.out.println("Student Found: " + temp.name);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Student not found");
    }

    static void deleteStudent(int id) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head.id == id) {
            head = head.next;
            System.out.println("Student deleted");
            return;
        }

        Node temp = head;
        while (temp.next != null && temp.next.id != id) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Student not found");
        } else {
            temp.next = temp.next.next;
            System.out.println("Student deleted");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    addStudent(id, name);
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    System.out.print("Enter ID to search: ");
                    searchStudent(sc.nextInt());
                    break;
                case 4:
                    System.out.print("Enter ID to delete: ");
                    deleteStudent(sc.nextInt());
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 5);

        sc.close();
    }
}

/* Node class (NO main method here) */
class Node {
    int id;
    String name;
    Node next;

    Node(int id, String name) {
        this.id = id;
        this.name = name;
        this.next = null;
    }
}
