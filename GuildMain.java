public class GuildMain {

    public static void main(String[] args) {

        try {

            // Upcasting ke array Agent[]
            Agent[] agents = {
                new Hacker("Zero", 100),
                new Cyborg("Titan", 150)
            };

            // Loop polymorphism
            for (Agent a : agents) {

                // Menjalankan method override
                a.ultimateSkill();

                // Cek apakah object implements Hackable
                if (a instanceof Hackable) {

                    // Downcasting
                    Hackable hacker = (Hackable) a;

                    // Memanggil method interface
                    hacker.bypassFirewall();
                }

                System.out.println();
            }

            // Uji Setter HP
            System.out.println("=== Simulasi Pertarungan ===");

            agents[0].setHp(50);
            System.out.println("HP Zero sekarang: " + agents[0].getHp());

            // HP minus -> throw exception
            agents[0].setHp(-10);

        } catch (DeadAgentException e) {

            // Menangkap custom exception
            System.out.println("Exception Tertangkap: " + e.getMessage());
        }
    }
}