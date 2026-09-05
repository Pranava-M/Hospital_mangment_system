package authentication;

import java.util.ArrayList;
import java.util.List;

import patient_account.PatientAccount;

/**
 * Manages patient authentication and records
 * Implements LoginProcessor interface for polymorphic behavior
 */
public class PatientManagement implements LoginProcessor {
    private static List<Patient> patientRecords = new ArrayList<>(); // Using List instead of Map
    private static List<String> patientIDs = new ArrayList<>();
    private static List<String> patientPasswords = new ArrayList<>();
    
    public PatientManagement() {
        System.out.println("Patient Management System");
    }

    @Override
    public void register(String id, String name, String password) {
        System.out.println("\nRegistering a Patient");
        patientIDs.add(id);
        patientPasswords.add(password);
        patientRecords.add(new Patient(name, password, id));
        System.out.println("Registered Patient " + id + " successfully!!!");
    }

    @Override
    public void login(String id, String password) {
        int index = patientIDs.indexOf(id);
        if(index == -1) {
            System.out.println("Invalid Patient ID");
        }
        else if(patientPasswords.get(index).equals(password)) { 
            System.out.println("Patient "+ id +" logged in Successfully...");
            new PatientAccount(getPatientById(id));
        }
        else {
            System.out.println("Wrong password...");
        }
    }
    
    // Helper method to get patient by ID
    public static Patient getPatientById(String id) {
        for(Patient patient : patientRecords) {
            if(patient.getPatientID().equals(id)) {
                return patient;
            }
        }
        return null;
    }

    // New method to list all patients
    public static void listAllPatients() {
        if (patientRecords.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }
        
        System.out.println("\nList of All Patients");
        System.out.println("--------------------");
        for (Patient patient : patientRecords) {
            patient.display();
            System.out.println("--------------------");
        }
    }

    // New method to search for a patient
    public static void searchPatient(String patientID) {
        Patient patient = getPatientById(patientID);
        if (patient == null) {
            System.out.println("Patient not found!");
            return;
        }
        
        System.out.println("\nPatient Details");
        System.out.println("---------------");
        patient.display();
        System.out.println("Prescriptions:");
        patient.displayPrescription();
    }

    // New method to remove a patient
    public static void removePatient(String patientID) {
        int index = patientIDs.indexOf(patientID);
        if (index == -1) {
            System.out.println("Patient not found!");
            return;
        }
        
        patientIDs.remove(index);
        patientPasswords.remove(index);
        patientRecords.removeIf(p -> p.getPatientID().equals(patientID));
        System.out.println("Patient " + patientID + " removed successfully!");
    }
}