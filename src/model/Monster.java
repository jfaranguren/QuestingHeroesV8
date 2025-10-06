package model;

public abstract class Monster extends Entity {

   public Monster(String name, int healthPoints, int powerPoints, Role role, int level) {
        super(name, healthPoints, powerPoints, role, level);
    }

    @Override
    public String toString() {

        return getName() + " - " + getHealthPoints() + " - " + getPowerPoints() + " - " + getRole() + " - " + this.getClass();

    }

    

   



}
