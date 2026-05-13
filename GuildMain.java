// ==========================
// File 6 : GuildMain.java
// ==========================

public class GuildMain {

    public static void main(String[] args) {

        try {

            // Komentar penjelas:
            // Upcasting object Hacker dan Cyborg ke array Agent[]
            Agent[] agents = {
                    new Hacker("ZeroGhost", 100),
                    new Cyborg("Titan-X", 120)
            };

            System.out.println("=== ULTIMATE SKILL ===");

            // Polymorphism berjalan di sini
            for (Agent agent : agents) {
                agent.ultimateSkill();
            }

            System.out.println("\n=== HACK SYSTEM ===");

            for (Agent agent : agents) {

                // Komentar penjelas:
                // instanceof digunakan untuk memfilter object
                // yang mengimplementasikan Hackable
                if (agent instanceof Hackable) {

                    // Komentar penjelas:
                    // Downcasting dari Agent ke Hackable
                    Hackable hacker = (Hackable) agent;

                    hacker.bypassFirewall();
                }
            }

            System.out.println("\n=== TEST DEAD AGENT ===");

            // Komentar penjelas:
            // Menyerang agent sampai HP minus untuk memicu exception
            agents[0].setHp(-50);

        } catch (DeadAgentException e) {

            // Try-Catch menangkap custom exception
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}