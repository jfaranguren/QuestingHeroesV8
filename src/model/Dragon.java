package model;

public class Dragon extends Monster {

    public Dragon(String name, int healthPoints, int powerPoints, Role role, int level) {
        super(name, healthPoints, powerPoints, role, level);
    }

    @Override
    public void takeDamage(int damage) {

        setHealthPoints(getHealthPoints() - damage + getLevel() % 3);
    }

}
