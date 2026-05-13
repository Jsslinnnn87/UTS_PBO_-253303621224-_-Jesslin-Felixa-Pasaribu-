// ==========================
// File 5 : Cyborg.java
// ==========================

public class Cyborg extends Agent {

    public Cyborg(String name, int hp) throws DeadAgentException {
        super(name, hp);
    }

    // Override abstract method dari Agent
    @Override
    public void ultimateSkill() {
        System.out.println(name + " menembakkan Laser Plasma!");
    }
}