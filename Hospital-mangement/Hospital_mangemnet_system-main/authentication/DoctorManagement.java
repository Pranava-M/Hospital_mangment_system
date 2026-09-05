package authentication;

import java.util.ArrayList;
import java.util.List;

import appointments.AppointmentHandling;
import doctor_account.DoctorAccount;

/**
 * Manages doctor authentication and records
 * Implements LoginProcessor interface for polymorphic behavior
 * Uses composition with Doctor class
 */
public class DoctorManagement implements LoginProcessor {
    private static List<Doctor> doctorRecords = new ArrayList<>(); // Using List instead of Map
    private static List<String> doctorIDs = new ArrayList<>();
    private static List<String> doctorPasswords = new ArrayList<>();
    
    public DoctorManagement() {
        System.out.println("Doctor Management System");
    }

    @Override
    public void register(String id, String name, String password) {
        System.out.println("\nRegistering a Doctor...");
        doctorIDs.add(id);
        doctorPasswords.add(password);
        doctorRecords.add(new Doctor(name, id));
        System.out.println("Registered Doctor " + id + " successfully!!!");
    }

    @Override
    public void login(String id, String password) {
        int index = doctorIDs.indexOf(id);
        if(index == -1) {
            System.out.println("Invalid Doctor ID");
        }
        else if(doctorPasswords.get(index).equals(password)) {
            System.out.println("Doctor "+ id +" logged in Successfully...");
            new DoctorAccount(getDoctorById(id));
        }        
        else {
            System.out.println("Wrong password...");
        }
    }
    
    // Helper method to get doctor by ID
    private static Doctor getDoctorById(String id) {
        for(Doctor doctor : doctorRecords) {
            if(doctor.getDoctorID().equals(id)) {
                return doctor;
            }
        }
        return null;
    }

    // New method to list all doctors
    public static void listAllDoctors() {
        if (doctorRecords.isEmpty()) {
            System.out.println("No doctors registered.");
            return;
        }
        
        System.out.println("\nList of All Doctors");
        System.out.println("--------------------");
        for (Doctor doctor : doctorRecords) {
            doctor.display();
            System.out.println("--------------------");
        }
    }

    // New method to search for a doctor
    public static void searchDoctor(String doctorID) {
        Doctor doctor = getDoctorById(doctorID);
        if (doctor == null) {
            System.out.println("Doctor not found!");
            return;
        }
        
        System.out.println("\nDoctor Details");
        System.out.println("---------------");
        doctor.display();
    }

    // New method to remove a doctor
    public static void removeDoctor(String doctorID) {
        int index = doctorIDs.indexOf(doctorID);
        if (index == -1) {
            System.out.println("Doctor not found!");
            return;
        }
        
        doctorIDs.remove(index);
        doctorPasswords.remove(index);
        doctorRecords.removeIf(d -> d.getDoctorID().equals(doctorID));
        System.out.println("Doctor " + doctorID + " removed successfully!");
    }
}