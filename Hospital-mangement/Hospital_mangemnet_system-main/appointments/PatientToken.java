package appointments;

/**
 * Represents a patient's token in the appointment system
 * Uses static counter to generate unique tokens
 */
public class PatientToken {
    private static int tokenCounter = 0;
    private String token;
    private String id;
    private String name;
    
    public PatientToken(String name, String id) {
        this.token = "P" + (++tokenCounter);
        this.name = name;
        this.id = id;
    }
    
    public String getToken() {
        return this.token;
    }
    
    public String getPatientName() {
        return name;
    }
    
    public String getPatientID() {
        return id;
    }
}