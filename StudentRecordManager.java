// StudentRecordManager.java
// data structures & sorting week #1

public class StudentRecordManager {

    
    // 1. student class
    
    static class Student {
        int id;
        String name;
        double gpa;

        public Student(int id, String name, double gpa) {
            this.id = id;
            this.name = name;
            this.gpa = gpa;
        }

        @Override
        public String toString() {
            return String.format("ID: %d | Name: %s | GPA: %.2f", id, name, gpa);
        }
    }

    
    // 2. array manager (w/ quick sort)
    
    static class StudentArrayManager {
        Student[] students;
        int size;

        public StudentArrayManager(int capacity) {
            students = new Student[capacity];
            size = 0;
        }

        // add student
        public void addStudent(Student s) {
            if (size < students.length) {
                students[size++] = s;
            } else {
                System.out.println("Array is full!");
            }
        }

        // delete student by id
        public void deleteStudent(int id) {
            for (int i = 0; i < size; i++) {
                if (students[i].id == id) {
                    for (int j = i; j < size - 1; j++) {
                        students[j] = students[j + 1];
                    }
                    students[--size] = null;
                    System.out.println("Deleted student with ID " + id);
                    return;
                }
            }
            System.out.println("Student not found!");
        }

        // search student by id
        public Student searchStudent(int id) {
            for (int i = 0; i < size; i++) {
                if (students[i].id == id) {
                    return students[i];
                }
            }
            return null;
        }

        // display all students
        public void displayAll() {
            for (int i = 0; i < size; i++) {
                System.out.println(students[i]);
            }
        }

        // recursive quick sort by GPA 
        public void quickSortByGPA() {
            quickSort(0, size - 1);
        }

        private void quickSort(int low, int high) {
            if (low < high) {
                int pivotIndex = partition(low, high);
                quickSort(low, pivotIndex - 1);
                quickSort(pivotIndex + 1, high);
            }
        }

        private int partition(int low, int high) {
            double pivot = students[high].gpa;
            int i = low - 1;
            for (int j = low; j < high; j++) {
                if (students[j].gpa > pivot) { // descending order
                    i++;
                    Student temp = students[i];
                    students[i] = students[j];
                    students[j] = temp;
                }
            }
            Student temp = students[i + 1];
            students[i + 1] = students[high];
            students[high] = temp;
            return i + 1;
        }
    }


    // 3. linked list manager
    
    static class LinkedListManager {
        class Node {
            Student student;
            Node next;

            Node(Student student) {
                this.student = student;
            }
        }

        private Node head;

        // insert student
        public void insert(Student s) {
            Node newNode = new Node(s);
            if (head == null) {
                head = newNode;
            } else {
                Node temp = head;
                while (temp.next != null)
                    temp = temp.next;
                temp.next = newNode;
            }
        }

        // delete student by id
        public void delete(int id) {
            if (head == null) return;
            if (head.student.id == id) {
                head = head.next;
                return;
            }

            Node temp = head;
            while (temp.next != null && temp.next.student.id != id)
                temp = temp.next;

            if (temp.next != null)
                temp.next = temp.next.next;
        }

        // search student by id
        public Student search(int id) {
            Node temp = head;
            while (temp != null) {
                if (temp.student.id == id)
                    return temp.student;
                temp = temp.next;
            }
            return null;
        }

        // display all students
        public void display() {
            Node temp = head;
            while (temp != null) {
                System.out.println(temp.student);
                temp = temp.next;
            }
        }
    }

    
    // 4. main method (testing)
    
    public static void main(String[] args) {
        System.out.println("=== Student Record Manager (Week 1) ===");

       
        StudentArrayManager arrayManager = new StudentArrayManager(10);
        arrayManager.addStudent(new Student(183730, "Joya", 3.83));
        arrayManager.addStudent(new Student(190570, "Jahmare", 3.0));
        arrayManager.addStudent(new Student(186279, "Anziya", 3.3));
        arrayManager.addStudent(new Student(183728, "Duke", 3.1));

        System.out.println("\nBefore Sorting:");
        arrayManager.displayAll();

        arrayManager.quickSortByGPA();
        System.out.println("\nAfter Sorting by GPA (Descending):");
        arrayManager.displayAll();

        System.out.println("\nSearching for student with ID 190570:");
        Student found = arrayManager.searchStudent(190570);
        System.out.println(found != null ? found : "Student not found!");

        arrayManager.deleteStudent(183730);
        System.out.println("\nAfter Deleting ID 183730:");
        arrayManager.displayAll();

        LinkedListManager listManager = new LinkedListManager();
        listManager.insert(new Student(186279, "Anziya", 3.3));
        listManager.insert(new Student(183730, "Joya", 3.83));
        listManager.insert(new Student(183728, "Duke", 3.1));
        listManager.insert(new Student(190570, "Jahmare", 3.0));

        System.out.println("\nLinked List Students:");
        listManager.display();

        System.out.println("\nSearching in Linked List for ID 2002:");
        Student found2 = listManager.search(2002);
        System.out.println(found2 != null ? found2 : "Student not found!");

        listManager.delete(2001);
        System.out.println("\nLinked List after deleting ID 2001:");
        listManager.display();
    }
}