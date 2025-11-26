package animals;

public interface AnimalMove {

    default void move() {
        System.out.println("Animal moves in general way");
    }
}
