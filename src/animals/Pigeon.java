package animals;

public class Pigeon extends Bird implements AnimalBehavior, AnimalMove {

    private String species;

    public Pigeon() {
        super();
        this.species = "City pigeon";
    }

    public Pigeon(String name, int age, double weight, String featherColor, String species) {
        super(name, age, weight, featherColor);
        this.species = species;
    }

    public Pigeon(String name, String species) {
        super(name);
        this.species = species;
    }

    public void deliverMessage() {
        System.out.println(name + " is delivering a message");
    }

    @Override
    public void eat() {
        System.out.println("pigeon eats grains");
    }

    @Override
    public String getVoice() {
        return "Coo Coo";
    }

    @Override
    public void sleep() {
        System.out.println(name + " the pigeon is sleeping");
    }

    @Override
    public void move() {
        System.out.println(name + " the pigeon flies");
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    @Override
    public String toString() {
        return super.toString() + ", species='" + species + "'";
    }
}
