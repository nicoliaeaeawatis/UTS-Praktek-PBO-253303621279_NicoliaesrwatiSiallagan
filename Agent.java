// Abstract Class
public abstract class Agent {

    // Protected agar bisa dipakai subclass
    protected String name;

    // Encapsulation -> private
    private int hp;

    // Constructor
    public Agent(String name, int hp) throws DeadAgentException {
        this.name = name;
        setHp(hp);
    }

    // Getter HP
    public int getHp() {
        return hp;
    }

    // Setter HP dengan validasi
    public void setHp(int hp) throws DeadAgentException {

        // Jika HP <= 0 maka throw exception
        if (hp <= 0) {
            throw new DeadAgentException(
                name + " telah kalah / mati!"
            );
        }

        this.hp = hp;
    }

    // Abstract Method
    public abstract void ultimateSkill();
}