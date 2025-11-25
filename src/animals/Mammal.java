package animals;

public class Mammal extends Animal {
    private boolean hasFur;

    public Mammal() {
        super();
        this.hasFur = false;
    }

    public Mammal(String name, int age, double weight, boolean hasFur) {
        super(name, age, weight);
        this.hasFur = hasFur;
    }

    public Mammal(String name) {
        super(name);
        this.hasFur = true;
    }

    public void getVoice() {
        System.out.println(getName() + " makes a mammal sound.");
    }

    public void eat() {
        System.out.println(getName() + " (mammal) is eating.");
    }

    public boolean isHasFur() { return hasFur; }
    public void setHasFur(boolean hasFur) { this.hasFur = hasFur; }

    public String toString() {
        return "Mammal{" + super.toString() + ", hasFur=" + hasFur + '}';
    }
}
