public class Dog extends Animal {

    private String animalName;
    private String animalSound;
    private boolean isPet;

    public Dog(String animalName, String animalSound, boolean isPet) {

        super(animalName, animalSound);
        this.isPet = isPet;
    }

    public boolean getIsPet() {
        return isPet;
    }

    public void isPet(boolean isPet) {
        this.isPet = isPet;
    }
}
