public class Herbivore extends Creature{
    @Override
    public void makeMove() {
        System.out.println("Moving " + speed + " steps.");
    }

    public void eat(Grass grass) {
        System.out.println("Eating " + grass);
    }

    public void die(){
        System.out.println("Herbivore died.");
    }
}
