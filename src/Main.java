import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PatientManager manager = new PatientManager();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n==========================================");
            System.out.println("  HOSPITAL PATIENT ADMISSION SYSTEM (2026)");
            System.out.println("==========================================");
            System.out.println("1. Register New Patient");
            System.out.println("2. Search Patient by ID");
            System.out.println("3. Update Patient Details");
            System.out.println("4. Delete Patient");
            System.out.println("5. Allocate Bed to Inpatient");
            System.out.println("6. Release Hospital Bed");
            System.out.println("7. Display Ward Layout & Reports");
            System.out.println("8. Exit Application");
            System.out.print("Select an option (1-8): ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number between 1 and 8.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Patient ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Enter First Name: ");
                    String fname = scanner.nextLine();
                    System.out.print("Enter Last Name: ");
                    String lname = scanner.nextLine();
                    System.out.print("Enter Age: ");
                    int age = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter Gender: ");
                    String gender = scanner.nextLine();
                    System.out.print("Enter Medical Condition: ");
                    String condition = scanner.nextLine();

                    System.out.println("Select Category: 1. INPATIENT  2. OUTPATIENT  3. EMERGENCY");
                    int catChoice = Integer.parseInt(scanner.nextLine());

                    if (catChoice == 1) {
                        System.out.print("Enter Ward Number: ");
                        int wardNum = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter Bed Number (1-20): ");
                        int bedNum = Integer.parseInt(scanner.nextLine());

                        Inpatient inpatient = new Inpatient(id, fname, lname, age, gender, condition, wardNum, bedNum);
                        if (manager.registerPatient(inpatient)) {
                            manager.getWard().allocateBed(bedNum, id);
                        }
                    } else if (catChoice == 2) {
                        Patient outpatient = new Patient(id, fname, lname, age, gender, condition, PatientCategory.OUTPATIENT);
                        manager.registerPatient(outpatient);
                    } else if (catChoice == 3) {
                        Patient emergency = new Patient(id, fname, lname, age, gender, condition, PatientCategory.EMERGENCY);
                        manager.registerPatient(emergency);
                    } else {
                        System.out.println("Invalid category selected!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Patient ID to Search: ");
                    String searchId = scanner.nextLine();
                    Patient found = manager.searchPatient(searchId);
                    if (found != null) {
                        found.displayDetails();
                    } else {
                        System.out.println("Patient not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Patient ID to Update: ");
                    String uId = scanner.nextLine();
                    System.out.print("New First Name: ");
                    String uFname = scanner.nextLine();
                    System.out.print("New Last Name: ");
                    String uLname = scanner.nextLine();
                    System.out.print("New Age: ");
                    int uAge = Integer.parseInt(scanner.nextLine());
                    System.out.print("New Medical Condition: ");
                    String uCond = scanner.nextLine();
                    manager.updatePatient(uId, uFname, uLname, uAge, uCond);
                    break;

                case 4:
                    System.out.print("Enter Patient ID to Delete: ");
                    String dId = scanner.nextLine();
                    manager.deletePatient(dId);
                    break;

                case 5:
                    System.out.print("Enter Inpatient ID: ");
                    String allocId = scanner.nextLine();
                    System.out.print("Enter Bed Number (1-20): ");
                    int allocBed = Integer.parseInt(scanner.nextLine());
                    manager.allocateBedToPatient(allocId, allocBed);
                    break;

                case 6:
                    System.out.print("Enter Bed Number to Release (1-20): ");
                    int relBed = Integer.parseInt(scanner.nextLine());
                    manager.releaseBed(relBed);
                    break;

                case 7:
                    manager.getWard().displayWardLayout();
                    manager.sortPatientsByLastName();
                    manager.displayAllPatients();
                    manager.displayOccupancyReport();
                    break;

                case 8:
                    running = false;
                    System.out.println("Exiting system. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please select 1 to 8.");
            }
        }
        scanner.close();
    }
}