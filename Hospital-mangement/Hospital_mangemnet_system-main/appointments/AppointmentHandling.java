package appointments;

import main_system.HospitalManagement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Manages doctor appointments and patient queues
 * Uses composition with PatientToken class
 */
public class AppointmentHandling {
    private static List<DoctorSchedule> doctorSchedules = new ArrayList<>();
    private static List<PatientQueue> patientQueues = new ArrayList<>();
    
    // Inner class representing doctor's schedule
    private static class DoctorSchedule {
        String date;
        String doctorName;
        
        public DoctorSchedule(String date, String doctorName) {
            this.date = date;
            this.doctorName = doctorName;
        }
    }
    
    // Inner class representing patient queue for a doctor
    private static class PatientQueue {
        String doctorName;
        List<PatientToken> patients = new ArrayList<>();
        
        public PatientQueue(String doctorName) {
            this.doctorName = doctorName;
        }
    }
    
    public static List<String> getDoctorsAvailable(String date) {
        List<String> doctors = new ArrayList<>();
        for(DoctorSchedule schedule : doctorSchedules) {
            if(schedule.date.equals(date)) {
                doctors.add(schedule.doctorName);
            }
        }
        return doctors;
    }
    
    public static boolean checkDoctorAvailability(String date, String name) {
        for(DoctorSchedule schedule : doctorSchedules) {
            if(schedule.date.equals(date) && schedule.doctorName.equals(name)) {
                return true;
            }
        }
        return false;
    }
    
    public static void setAppointment(String patientName, String doctorName, String patientID) {
        PatientQueue queue = getPatientQueue(doctorName);
        if(queue == null) {
            queue = new PatientQueue(doctorName);
            patientQueues.add(queue);
        }
        queue.patients.add(new PatientToken(patientName, patientID));
    }
    
    public static void doctorCheckIn(String doctorName) {
        if(getPatientQueue(doctorName) != null) {
            System.out.println("Already Checked-in");
            return;
        }
        
        Scanner scanner = HospitalManagement.scanner;
        patientQueues.add(new PatientQueue(doctorName));
        System.out.print("Enter Date: ");
        String date = scanner.next();
        doctorSchedules.add(new DoctorSchedule(date, doctorName));
        System.out.println("Checked-in Successfully");
    }
    
    public static void viewWaitingPatients(String doctorName) {
        PatientQueue queue = getPatientQueue(doctorName);
        if(queue == null || queue.patients.isEmpty()) {
            System.out.println("No patients Waiting...");
            return;
        }
        
        System.out.println("Patient Waiting List");
        System.out.println("======================");
        for(int i = 0; i < queue.patients.size(); i++) {
            PatientToken patient = queue.patients.get(i);
            System.out.println(i + "\t" + patient.getToken() + "\t" + patient.getPatientName());
        }
    }
    
    public static PatientToken getFirstPatient(String doctorName) {
        PatientQueue queue = getPatientQueue(doctorName);
        if(queue == null || queue.patients.isEmpty()) {
            return null;
        }
        return queue.patients.remove(0);
    }
    
    public static void checkOutDoctor(String doctorName) {
        Scanner scanner = HospitalManagement.scanner;
        System.out.print("Enter date: ");
        String date = scanner.next();
        
        // Remove doctor schedule
        doctorSchedules.removeIf(schedule -> 
            schedule.date.equals(date) && schedule.doctorName.equals(doctorName));
        
        // Remove patient queue
        patientQueues.removeIf(queue -> queue.doctorName.equals(doctorName));
        System.out.println("Checked-out Successfully...");
    }
    //queue is first in -out
    // Helper method to get patient queue for a doctor
    private static PatientQueue getPatientQueue(String doctorName) {
        for(PatientQueue queue : patientQueues) {
            if(queue.doctorName.equals(doctorName)) {
                return queue;
            }
        }
        return null;
    }
}