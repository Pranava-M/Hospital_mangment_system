package authentication;

/**
 * Doctor class representing medical professionals in the system
 * Will be extended by specialized doctor types in future
 */
public class Doctor {
    protected String name;
    protected String doctorID;
    
    public Doctor(String name, String doctorID) {
        this.name = name;
        this.doctorID = doctorID;
    }
    
    public void display() {
        System.out.println("Name: " + this.name);
        System.out.println("DoctorID: " + this.doctorID);
    }
    
    public String getName() {
        return name;
    }
    
    public String getDoctorID() {
        return doctorID;
    }
}