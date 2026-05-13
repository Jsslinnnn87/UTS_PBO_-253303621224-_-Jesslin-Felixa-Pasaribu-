// ==========================
// File 4 : Hacker.java
// ==========================

public class Hacker extends Agent implements Hackable {

    public Hacker(String name, int hp) throws DeadAgentException {
        super(name, hp);
    }

    // Override abstract method dari Agent
    @Override
    public void ultimateSkill() {
        System.out.println(name + " menyebarkan Virus EMP!");
    }

    // Override method dari interface Hackable
    @Override
    public void bypassFirewall() {
        System.out.println("Firewall jebol dalam 3 detik.");
    }
}