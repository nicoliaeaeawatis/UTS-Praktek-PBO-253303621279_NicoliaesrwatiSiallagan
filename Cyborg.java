// Subclass
public class Cyborg extends Agent {

    // Constructor
    public Cyborg(String name, int hp) throws DeadAgentException {
        super(name, hp);
    }

    // Override method abstract
    @Override
    public void ultimateSkill() {
        System.out.println(name + " : Menembakkan Laser Plasma!");
    }
}