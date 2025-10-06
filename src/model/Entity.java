package model;

public abstract class Entity {

    private String name;
    private int healthPoints;
    private int powerPoints;
    private Role role;
    private int level;
    private int xPosition;
    private int yPosition;
    
    public Entity(String name, int healthPoints, int powerPoints, Role role, int level) {
        this.name = name;
        this.healthPoints = healthPoints;
        this.powerPoints = powerPoints;
        this.role = role;
        this.level = level;
    }

    /**
     * Descripcion: Retorna el poder de ataque del monstruo
     * 
     * @return int, el poder de ataque del monstruo
     */
    public int attack() {
        return powerPoints;
    }

    /**
     * Descripcion: Permite "hacer danio" al monstruo modificando sus puntos de vida
     * 
     * @param damage int, el danio que recibe el monstruo
     */
    public void takeDamage(int damage) {

        healthPoints -= damage;

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHealthPoints() {
        return healthPoints;
    }

    public void setHealthPoints(int healthPoints) {
        this.healthPoints = healthPoints;
    }

    public int getPowerPoints() {
        return powerPoints;
    }

    public void setPowerPoints(int powerPoints) {
        this.powerPoints = powerPoints;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public int getxPosition() {
        return xPosition;
    }

    public void setxPosition(int xPosition) {
        this.xPosition = xPosition;
    }

    public int getyPosition() {
        return yPosition;
    }

    public void setyPosition(int yPosition) {
        this.yPosition = yPosition;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    

    
}
