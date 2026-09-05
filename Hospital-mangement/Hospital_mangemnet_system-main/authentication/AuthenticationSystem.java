package authentication;

import java.util.Scanner;
import main_system.HospitalManagement;

/**
 * Handles authentication processes (login/registration) for both patients and doctors
 * Uses composition with LoginProcessor for polymorphic behavior
 */
public class AuthenticationSystem {
    private final LoginProcessor loginProcessor;
    
    public AuthenticationSystem(LoginProcessor loginProcessor) {
        this.loginProcessor = loginProcessor;
    }
    
    // Handles new registration using polymorphism
    public void newRegistrationManager(String id, String name, String password) {
        loginProcessor.register(id, name, password);
        HospitalManagement.HomeMenu();
    }
    
    // Handles login using polymorphism
    public void loginManager(String id, String password) {
        loginProcessor.login(id, password);
        HospitalManagement.HomeMenu();
    }    
}