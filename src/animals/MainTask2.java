package animals;

public class MainTask2 {
    public static void main(String[] args) {

        Animal[] animals = new Animal[3];
        animals[0] = new Dog("Buddy", 3, 15.5, "Black", "Labrador");
        animals[1] = new Pigeon("Sky", "Racing Pigeon");
        animals[2] = new Blowfish("Puffy", true);

        AnimalBehavior[] behaviors = new AnimalBehavior[3];
        behaviors[0] = (Dog) animals[0];
        behaviors[1] = (Pigeon) animals[1];
        behaviors[2] = (Blowfish) animals[2];

        System.out.println("Sleeping");
        for (AnimalBehavior ab : behaviors) {
            ab.sleep();
        }

        System.out.println("\n Moving");
        for (Animal a : animals) {
            if (a instanceof AnimalMove) {
                ((AnimalMove) a).move();
            }
        }

        System.out.println("\n Names");
        for (Animal a : animals) {
            AnimalName.name(a.getName());
        }
    }
}
