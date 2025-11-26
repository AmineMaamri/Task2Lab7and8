package animals;

public class Fish extends Animal {

    protected String waterType;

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
        this.waterType = "Freshwater";
    }

    public void swim() {
        System.out.println("The fish is swimming");
    }

    @Override
    public void eat() {
        System.out.println("Fish eats small organisms");
    }

    @Override
    public String getVoice() {
        return "Fish has no voice";
    }

    public String getWaterType() {
        return waterType;
    }

    public void setWaterType(String waterType) {
        this.waterType = waterType;
    }

    @Override
    public String toString() {
        return super.toString() + ", waterType='" + waterType + "'";
    }
}
