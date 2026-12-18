package patient_account;

import main_system.HospitalManagement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import authentication.Patient;
import appointments.*;

/**
 * Represents a patient's account and provides patient-specific functionality
 * Uses composition with Patient class
 */
public class PatientAccount {
    private Patient patient;
    
    public PatientAccount(Patient patient) {
        this.patient = patient;
        this.patientMenu();
    }
    
    public void patientMenu() {
        int choice = 0;
        while(choice != 5) {
            Scanner scanner = HospitalManagement.scanner;
            System.out.println("\nPatient Menu");
            System.out.println("---------------");
            System.out.println("1. Get Doctor's Appointment");
            System.out.println("2. View Available Doctors");
            System.out.println("3. Access My Medical Records");
            System.out.println("4. Medicine from Pharmacy");
            System.out.println("5. Logout");
            System.out.print("Enter your choice: ");
            choice = HospitalManagement.readInt();
            
            switch(choice) {
                case 1: this.getAppointment();
                        break;
                case 2: this.viewAvailableDoctors();
                        break;
                case 3: this.accessMedicalRecords();
                        break;
                case 4: this.getMedicine();
                        break;
                case 5: System.out.println("Logging Out...");
                        break;
                default: System.out.println("Wrong Choice");
            }
        }
    }
    
    public String viewAvailableDoctors() {
        Scanner scanner = HospitalManagement.scanner;
        System.out.print("Enter the date: ");
        String date = scanner.next();
        
        List<String> doctorList = AppointmentHandling.getDoctorsAvailable(date);
        if(doctorList.isEmpty()) {
            System.out.println("No doctors Available...");
            return null;
        }
        
        System.out.println("\nAvailable Doctors");
        System.out.println("----------------------");
        for(int i = 0; i < doctorList.size(); i++) {
            System.out.println((i+1) + ". " + doctorList.get(i));
        }
        return date;
    }
    
    public void getAppointment() {
        String date = this.viewAvailableDoctors();
        if(date == null) {
            System.out.println("Try Again Later...");
            return;
        }
        
        Scanner scanner = HospitalManagement.scanner;
        System.out.print("Enter the doctor's name: ");
        String doctorName = scanner.next();
        
        if(AppointmentHandling.checkDoctorAvailability(date, doctorName)) {
            AppointmentHandling.setAppointment(
                patient.getPatientName(), 
                doctorName, 
                patient.getPatientID()
            );
            System.out.println("Appointment set successfully!");
        } else {
            System.out.println("Doctor Not Available...");
        }
    }
    
    public void accessMedicalRecords() {
        patient.displayPrescription();
    }
    
    public void getMedicine() {
        Scanner scanner = HospitalManagement.scanner;
        System.out.print("Enter date of prescription: ");
        String date = scanner.next();
        
        List<String> medicines = patient.getPrescriptionByDate(date);
        if(medicines.isEmpty()) {
            System.out.println("No prescription found for this date");
            return;
        }
        
        System.out.println("\nMedicines prescribed on " + date + ":");
        for(String medicine : medicines) {
            System.out.println("- " + medicine);
        }
        System.out.println("Medicines obtained...");
    }
}