import java.util.Scanner;

class Patient 
{
    int id;
    String name;
    String disease;
    int age;
}

public class HospitalManagement 
{
    Patient patients[] = new Patient[100];
    int count = 0;

    // Add Patient
    public void addPatient(Scanner sc) 
{
        Patient p = new Patient();

        System.out.println("Enter Patient ID:");
        p.id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Patient Name:");
        p.name = sc.nextLine();

        System.out.println("Enter Disease:");
        p.disease = sc.nextLine();

        System.out.println("Enter Age:");
        p.age = sc.nextInt();

        patients[count] = p;
        count++;
        System.out.println("****** Patient Added ******");
    }

    // View Patients
    public void viewPatients() 
{
        if (count == 0) 
{
            System.out.println("No patients available.");
        } else 
{
            for (int i = 0; i < count; i++) {
                System.out.println("ID: " + patients[i].id + ", Name: " + patients[i].name +
                                   ", Disease: " + patients[i].disease + ", Age: " + patients[i].age);
            }
        }
        System.out.println("****** View Patients ******");
    }

    // Update Patient
    public void updatePatient(Scanner sc) 
{
        System.out.println("Please enter existing Patient ID to update:");
        int id = sc.nextInt();
        sc.nextLine();
        boolean found = false;

        for (int i = 0; i < count; i++) 
{
            if (patients[i].id == id) 
{
                System.out.println("Enter new Name:");
                patients[i].name = sc.nextLine();

                System.out.println("Enter new Disease:");
                patients[i].disease = sc.nextLine();

                System.out.println("Enter new Age:");
                patients[i].age = sc.nextInt();

                System.out.println("****** Patient Updated Successfully ******");
                found = true;
                break;
            }
        }

        if (!found) 
{
            System.out.println("Patient with ID " + id + " not found.");
        }
    }

    // Delete Patient
    public void deletePatient(Scanner sc) 
{
        System.out.println("Please enter Patient ID to delete:");
        int id = sc.nextInt();
        boolean found = false;

        for (int i = 0; i < count; i++) 
{
            if (patients[i].id == id) 
{
                // Shift array elements
                for (int j = i; j < count - 1; j++) 
{
                    patients[j] = patients[j + 1];
                }
                patients[count - 1] = null;
                count--;
                System.out.println("****** Patient Deleted Successfully ******");
                found = true;
                break;
            }
        }

        if (!found) 
{
            System.out.println("Patient with ID " + id + " not found.");
        }
    }

    // Run Menu
    public void run() 
{
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n--- Hospital Management System ---");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) 
{
                case 1:
                    addPatient(sc);
                    break;
                case 2:
                    viewPatients();
                    break;
                case 3:
                    updatePatient(sc);
                    break;
                case 4:
                    deletePatient(sc);
                    break;
                case 5:
                    System.out.println("Exit...");
                    break;
                default:
                    System.out.println("Invalid Choice.");
            }
        } while (choice != 5);
    }

    public static void main(String args[]) 
{
        HospitalManagement hm = new HospitalManagement();
        hm.run();
    }
}