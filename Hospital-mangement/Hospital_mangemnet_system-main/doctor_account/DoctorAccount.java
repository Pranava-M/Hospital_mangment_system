package doctor_account;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import authentication.PatientManagement;
import authentication.Doctor;
import authentication.Patient;
import authentication.Patient.Prescription;
import appointments.*;
import main_system.HospitalManagement;

/**
 * Represents a doctor's account and provides doctor-specific functionality
 * Uses composition with Doctor class
 */
public class DoctorAccount {
    private Doctor doctor;
    
    public DoctorAccount(Doctor doctor) {
        this.doctor = doctor;
        this.doctorMenu();
    }
    
    public void doctorMenu() {
        int choice = 0;
        while(choice != 9) {
            Scanner scanner = HospitalManagement.scanner;
            System.out.println("\nDoctor Menu");
            System.out.println("---------------");
            System.out.println("1. Check-in");
            System.out.println("2. View My Patients");
            System.out.println("3. Consult Patients");
            System.out.println("4. View Patient Records");
            System.out.println("5. Write Prescription");
            System.out.println("6. Admit Patient");
            System.out.println("7. Discharge Patient");
            System.out.println("8. Check-out");
            System.out.println("9. Logout");
            System.out.print("Enter your choice: ");
            choice = HospitalManagement.readInt();
            
            switch(choice) {
                case 1: AppointmentHandling.doctorCheckIn(doctor.getName());
                        break;
                case 2: AppointmentHandling.viewWaitingPatients(doctor.getName());
                        break;
                case 3: this.consultPatients();
                        break;
                case 4: System.out.print("Enter PatientID: ");
                        String patientID = scanner.next();
                        viewPatientRecords(patientID);
                        break;
                case 5: this.writePrescriptionForPatient();
                        break;
                case 6: this.admittingPatient();
                        break;
                case 7: this.dischargingPatient();
                        break;
                case 8: AppointmentHandling.checkOutDoctor(doctor.getName());
                        break;
                case 9: System.out.println("Logging Out...");
                        break;
                default: System.out.println("Wrong Choice");
            }
        }
    }
    
    public void consultPatients() {
        PatientToken consultingPatient = AppointmentHandling.getFirstPatient(doctor.getName());
        if(consultingPatient == null) {
            System.out.println("No Patient...");
            return;
        }
        System.out.println("Consulting Patient " + consultingPatient.getPatientName() + "...");
        this.viewPatientRecords(consultingPatient.getPatientID());
    }
    
    public void viewPatientRecords(String patientID) {
        Patient patient = PatientManagement.getPatientById(patientID);
        if(patient == null) {
            System.out.println("No Such Patient Available...");
            return;
        }
        System.out.println("Patient Details");
        System.out.println("--------------------");
        patient.displayPrescription();
    }
    
    public void writePrescriptionForPatient() {
        Scanner scanner = HospitalManagement.scanner;
        System.out.print("Enter patientID: ");
        String patientID = scanner.next();
        System.out.print("Enter date: ");
        String date = scanner.next();
        
        List<String> medicines = new ArrayList<>();
        char choice = 'y';
        while(choice == 'y') {
            System.out.print("Enter prescription: ");
            medicines.add(scanner.next());
            System.out.print("Do you want to add more(y/n): ");
            choice = scanner.next().charAt(0);
        }
        
        Patient patient = PatientManagement.getPatientById(patientID);
        if(patient != null) {
            patient.addPrescription(new Patient.Prescription(date, medicines));
            System.out.println("Prescription added successfully");
        } else {
            System.out.println("Invalid Patient ID...");
        }
    }
    
    public void admittingPatient() {
        Scanner scanner = HospitalManagement.scanner;
        System.out.print("Enter patientID: ");
        String patientID = scanner.next();
        HospitalManagement.bedManagement.admitPatient(patientID);
    }
    
    public void dischargingPatient() {
        Scanner scanner = HospitalManagement.scanner;
        System.out.print("Enter patientID: ");
        String patientID = scanner.next();
        HospitalManagement.bedManagement.dischargePatient(patientID);
    }
}