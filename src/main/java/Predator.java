public class Predator extends Creature{
    private int attackPower;

    @Override
    public void makeMove(){
        System.out.println("Moving " + speed + " steps.");
    }

    public void attack(Herbivore herbivore){
        System.out.println("Eating " + herbivore);
        herbivore.healthPoint--;
    }

    public void die(){
        System.out.println("Predator died.");
    }
}
