package authentication;

/**
 * Interface defining authentication contract
 * Enables polymorphism through interface implementation
 */
public interface LoginProcessor {
    void register(String id, String name, String password);
    void login(String id, String password);
}