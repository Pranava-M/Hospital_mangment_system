package main_system;

import java.util.Scanner;
import authentication.*;
import authentication.Patient.Prescription;
import in_patient_management.BedManagement;

public class HospitalManagement {
    public static BedManagement bedManagement = new BedManagement();
    private static AuthenticationSystem patientAuth;
    private static AuthenticationSystem doctorAuth;

    /** The one Scanner on System.in. Every menu shares it: separate Scanners each buffer input and lose keystrokes. */
    public static final Scanner scanner = new Scanner(System.in);

    /** Reads a menu choice, asking again instead of crashing when the input is not a number. */
    public static int readInt() {
        while (!scanner.hasNextInt()) {
            if (!scanner.hasNext()) {
                throw new java.util.NoSuchElementException("No more input");
            }
            System.out.print("Please enter a number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    public static void main(String[] args) {
        initializeSystem();
        HomeMenu();
    }

    public static void HomeMenu() {
        int choice = 0;
        while (choice != 4) {
            System.out.println("\nHospital Management System");
            System.out.println("--------------------------");
            System.out.println("1. Patient Login/Registration");
            System.out.println("2. Doctor Login/Registration");
            System.out.println("3. Admin Functions");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = readInt();

            switch (choice) {
                case 1:
                    patientMenu();
                    break;
                case 2:
                    doctorMenu();
                    break;
                case 3:
                    adminMenu();
                    break;
                case 4:
                    System.out.println("Exiting system...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void patientMenu() {
        int choice = 0;
        while (choice != 3) {
            System.out.println("\nPatient Portal");
            System.out.println("--------------");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Back");
            System.out.print("Enter your choice: ");
            choice = readInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Patient ID: ");
                    String pid = scanner.next();
                    System.out.print("Enter Password: ");
                    String ppwd = scanner.next();
                    patientAuth.loginManager(pid, ppwd);
                    break;
                case 2:
                    System.out.print("Enter Patient ID: ");
                    String rid = scanner.next();
                    System.out.print("Enter Name: ");
                    String rname = scanner.next();
                    System.out.print("Enter Password: ");
                    String rpwd = scanner.next();
                    patientAuth.newRegistrationManager(rid, rname, rpwd);
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void doctorMenu() {
        int choice = 0;
        while (choice != 3) {
            System.out.println("\nDoctor Portal");
            System.out.println("-------------");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Back");
            System.out.print("Enter your choice: ");
            choice = readInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Doctor ID: ");
                    String did = scanner.next();
                    System.out.print("Enter Password: ");
                    String dpwd = scanner.next();
                    doctorAuth.loginManager(did, dpwd);
                    break;
                case 2:
                    System.out.print("Enter Doctor ID: ");
                    String drid = scanner.next();
                    System.out.print("Enter Name: ");
                    String drname = scanner.next();
                    System.out.print("Enter Password: ");
                    String drpwd = scanner.next();
                    doctorAuth.newRegistrationManager(drid, drname, drpwd);
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void adminMenu() {
        int choice = 0;
        while (choice != 7) {
            System.out.println("\nAdmin Portal");
            System.out.println("------------");
            System.out.println("1. List All Patients");
            System.out.println("2. Search Patient");
            System.out.println("3. Remove Patient");
            System.out.println("4. List All Doctors");
            System.out.println("5. Search Doctor");
            System.out.println("6. Remove Doctor");
            System.out.println("7. Back");
            System.out.print("Enter your choice: ");
            choice = readInt();

            switch (choice) {
                case 1:
                    PatientManagement.listAllPatients();
                    break;
                case 2:
                    System.out.print("Enter Patient ID to search: ");
                    String searchPid = scanner.next();
                    PatientManagement.searchPatient(searchPid);
                    break;
                case 3:
                    System.out.print("Enter Patient ID to remove: ");
                    String removePid = scanner.next();
                    PatientManagement.removePatient(removePid);
                    break;
                case 4:
                    DoctorManagement.listAllDoctors();
                    break;
                case 5:
                    System.out.print("Enter Doctor ID to search: ");
                    String searchDid = scanner.next();
                    DoctorManagement.searchDoctor(searchDid);
                    break;
                case 6:
                    System.out.print("Enter Doctor ID to remove: ");
                    String removeDid = scanner.next();
                    DoctorManagement.removeDoctor(removeDid);
                    break;
                case 7:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void initializeSystem() {
        patientAuth = new AuthenticationSystem(new PatientManagement());
        doctorAuth = new AuthenticationSystem(new DoctorManagement());
    }
}