import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        boolean running = true;

        while (running) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Display All");
            System.out.println("6. Exit");

            System.out.print("Choice: ");
            int choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("ID: ");
                    int id = input.nextInt();
                    input.nextLine();

                    System.out.print("Name: ");
                    String name = input.nextLine();

                    System.out.print("Department: ");
                    String dep = input.nextLine();

                    System.out.print("GPA: ");
                    double gpa = input.nextDouble();

                    manager.addStudent(new Student(id, name, dep, gpa));
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    int searchId = input.nextInt();

                    Student found = manager.searchStudent(searchId);

                    if (found != null)
                        System.out.println(found);
                    else
                        System.out.println("Not found.");
                    break;

                case 3:
                    System.out.print("ID: ");
                    int updateId = input.nextInt();
                    input.nextLine();

                    System.out.print("New Name: ");
                    String newName = input.nextLine();

                    System.out.print("New Department: ");
                    String newDep = input.nextLine();

                    System.out.print("New GPA: ");
                    double newGpa = input.nextDouble();

                    manager.updateStudent(updateId, newName, newDep, newGpa);
                    break;

                case 4:
                    System.out.print("ID: ");
                    int deleteId = input.nextInt();

                    manager.deleteStudent(deleteId);
                    break;

                case 5:
                    manager.displayAll();
                    break;

                case 6:
                    System.out.println("Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

            
            if (running) {
                System.out.print("\nDo you want to continue? (yes/no): ");
                input.nextLine(); // flush the buffer
                String answer = input.nextLine().trim().toLowerCase();

                if (answer.equals("no")) {
                    System.out.println("Goodbye!");
                    running = false;
                }
            }
        }

        input.close();
    }
}
