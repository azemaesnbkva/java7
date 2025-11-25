package animals;

public class Fish extends Animal {
    private String waterType;

    public Fish() {
        super();
        this.waterType = "Freshwater";
    }

    public Fish(String name, int age, double weight, String waterType) {
        super(name, age, weight);
        this.waterType = waterType;
    }

    public Fish(String name) {
        super(name);
        this.waterType = "Saltwater";
    }

    public void getVoice() {
        System.out.println(getName() + " makes blub-blub.");
    }

    public String getWaterType() { return waterType; }
    public void setWaterType(String waterType) { this.waterType = waterType; }

    public String toString() {
        return "Fish{" + super.toString() + ", waterType='" + waterType + "'}";
    }
}
