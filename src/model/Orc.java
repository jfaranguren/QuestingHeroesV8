package model;

public class Orc extends Monster{

    private String battlecry;

    public Orc(String name, int healthPoints, int powerPoints, Role role, int level, String battlecry) {
        super(name, healthPoints, powerPoints, role, level);
        this.battlecry = battlecry;
    }

    
    
}
