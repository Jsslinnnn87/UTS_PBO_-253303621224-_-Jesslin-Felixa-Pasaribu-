// ==========================
// File 1 : DeadAgentException.java
// ==========================

public class DeadAgentException extends Exception {

    // Komentar penjelas:
    // Constructor custom exception untuk mengirim pesan error
    public DeadAgentException(String message) {
        super(message);
    }
}