package authentication;

import java.util.ArrayList;
import java.util.List;

/**
 * Patient class representing system users
 * Contains medical information and prescriptions
 */
public class Patient {
    private String name;
    private String password;
    private String patientID;
    private List<Prescription> prescriptions = new ArrayList<>();
    
    public Patient(String name, String password, String patientID) {
        this.name = name;
        this.password = password;
        this.patientID = patientID;
    }
    
    public void display() {
        System.out.println("Name: " + this.name);
        System.out.println("PatientID: " + this.patientID);
    }
    
    public String getPatientName() {
        return this.name;
    }
    
    public void displayPrescription() {
        if(prescriptions.isEmpty()) {
            System.out.println("No prescriptions available");
            return;
        }
        for(Prescription prescription : prescriptions) {
            prescription.display();
        }
    }
    
    public List<String> getPrescriptionByDate(String date) {
        for(Prescription prescription : prescriptions) {
            if(prescription.getDate().equals(date)) {
                return prescription.getMedicines();
            }
        }
        return new ArrayList<>();
    }
    
    public String getPatientID() {
        return this.patientID;
    }
    
    public void addPrescription(Prescription prescription) {
        this.prescriptions.add(prescription);
    }
    
    // Inner class representing a prescription
    public static class Prescription {
        private String date;
        private List<String> medicines;
        
        public Prescription(String date, List<String> medicines) {
            this.date = date;
            this.medicines = medicines;
        }
        
        public void display() {
            System.out.println("Date: " + date);
            System.out.println("Medicines:");
            for(String medicine : medicines) {
                System.out.println("- " + medicine);
            }
        }
        
        public String getDate() {
            return date;
        }
        
        public List<String> getMedicines() {
            return medicines;
        }
    }
}