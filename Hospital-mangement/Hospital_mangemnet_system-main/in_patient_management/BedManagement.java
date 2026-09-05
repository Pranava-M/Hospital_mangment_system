package in_patient_management;

import java.util.ArrayList;
import java.util.List;

/**
 * Manages hospital beds and patient admissions
 * Uses composition with Bed class
 */
public class BedManagement {
    private List<Bed> beds;
    private final int totalBeds = 100;
    
    public BedManagement() {
        beds = new ArrayList<>();
        // Initialize beds (101-200)
        for(int i = 1; i <= totalBeds; i++) {
            beds.add(new Bed(100 + i));
        }
    }
    
    public void admitPatient(String patientID) {
        Bed availableBed = getAvailableBed();
        if(availableBed == null) {
            System.out.println("Sorry... No Beds Available");
            return;
        }
        availableBed.assignPatient(patientID);
        System.out.println("Patient " + patientID + " assigned to Bed " + availableBed.getBedNumber());
    }
    
    public void dischargePatient(String patientID) {
        for(Bed bed : beds) {
            if(bed.getPatientID() != null && bed.getPatientID().equals(patientID)) {
                bed.release();
                System.out.println("Patient " + patientID + " discharged from Bed " + bed.getBedNumber());
                return;
            }
        }
        System.out.println("Patient Not Found!!!");
    }
    
    // Helper method to find available bed
    private Bed getAvailableBed() {
        for(Bed bed : beds) {
            if(bed.isAvailable()) {
                return bed;
            }
        }
        return null;
    }
    
    // Inner class representing a hospital bed
    private static class Bed {
        private int bedNumber;
        private String patientID;
        
        public Bed(int bedNumber) {
            this.bedNumber = bedNumber;
        }
        
        public boolean isAvailable() {
            return patientID == null;
        }
        
        public void assignPatient(String patientID) {
            this.patientID = patientID;
        }
        
        public void release() {
            this.patientID = null;
        }
        
        public int getBedNumber() {
            return bedNumber;
        }
        
        public String getPatientID() {
            return patientID;
        }
    }
}