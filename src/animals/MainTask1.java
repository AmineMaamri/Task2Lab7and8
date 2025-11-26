package animals;

public class MainTask1 {
    public static void main(String[] args) {

        Animal[] animals = new Animal[3];

        animals[0] = new Dog("Buddy", 3, 15.5, "Black", "Labrador"); // full constructor
        animals[1] = new Pigeon("Sky", "Racing Pigeon");             // partial constructor
        animals[2] = new Blowfish("Puffy", true);                     // partial constructor

        for (int i = 0; i < animals.length; i++) {
            System.out.println(animals[i]);          // toString
            animals[i].eat();                        // eat()
            System.out.println("Voice: " + animals[i].getVoice());
            System.out.println();
        }

        ((Dog) animals[0]).play();
        ((Pigeon) animals[1]).deliverMessage();
        ((Blowfish) animals[2]).inflate();
    }
}
