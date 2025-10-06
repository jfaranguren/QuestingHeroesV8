package model;

public class Slime extends Monster {

    public Slime(String name, int healthPoints, int powerPoints, Role role, int level) {
        super(name, healthPoints, powerPoints, role, level);
    }

    @Override
    public int attack(){
        return getPowerPoints()+(2*getLevel());
    }

    
    
}
