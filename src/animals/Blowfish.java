package animals;

public class Blowfish extends Fish {
    private boolean poisonous;

    public Blowfish() {
        super();
        this.poisonous = true;
    }

    public Blowfish(String name, int age, double weight, String waterType, boolean poisonous) {
        super(name, age, weight, waterType);
        this.poisonous = poisonous;
    }

    public Blowfish(String name) {
        super(name);
        this.poisonous = true;
    }

    public void getVoice() {
        System.out.println(getName() + " says: (silent fish noises)");
    }

    public void inflate() {
        System.out.println(getName() + " inflates into a ball!");
    }

    public boolean isPoisonous() { return poisonous; }
    public void setPoisonous(boolean poisonous) { this.poisonous = poisonous; }

    public String toString() {
        return "Blowfish{" + super.toString() + ", poisonous=" + poisonous + '}';
    }
}
