// ==========================
// File 3 : Agent.java
// ==========================

public abstract class Agent {

    protected String name;
    private int hp;

    // Constructor inisialisasi name dan hp awal
    public Agent(String name, int hp) throws DeadAgentException {
        this.name = name;
        setHp(hp);
    }

    // Getter HP
    public int getHp() {
        return hp;
    }

    // Setter HP dengan validasi exception
    public void setHp(int hp) throws DeadAgentException {

        // Komentar penjelas:
        // Jika HP <= 0 maka agent dianggap mati
        if (hp <= 0) {
            throw new DeadAgentException(name + " telah mati karena HP <= 0!");
        }

        this.hp = hp;
    }

    // Getter Name
    public String getName() {
        return name;
    }

    // Abstract method wajib dioverride subclass
    public abstract void ultimateSkill();
}