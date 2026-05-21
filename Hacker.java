// Subclass
public class Hacker extends Agent implements Hackable {

    // Constructor
    public Hacker(String name, int hp) throws DeadAgentException {
        super(name, hp);
    }

    // Override method abstract
    @Override
    public void ultimateSkill() {
        System.out.println(name + " : Menyebarkan Virus EMP!");
    }

    // Override method interface
    @Override
    public void bypassFirewall() {
        System.out.println(name + " : Firewall jebol dalam 3 detik.");
    }
}
