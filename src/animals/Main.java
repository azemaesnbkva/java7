package animals;

public class Main {
    public static void main(String[] args) {

        Animal[] animals = new Animal[6];

        animals[0] = new Dog("Rex", 5, 20.5, true, "German Shepherd");
        animals[1] = new Mammal("Elephant", 25, 1200.0, false);
        animals[2] = new Pigeon("Blue");
        animals[3] = new Bird("Parrot", 2, 0.5, "Green");
        animals[4] = new Blowfish("Puffy", 1, 0.3, "Saltwater", true);
        animals[5] = new Fish("Goldie", 1, 0.2, "Freshwater");

        for (Animal a : animals) {
            System.out.println(a.toString());
            a.getVoice();
            a.eat();
            System.out.println();
        }

        ((Dog) animals[0]).fetch();
        ((Pigeon) animals[2]).deliverMessage();
        ((Blowfish) animals[4]).inflate();
    }
}
