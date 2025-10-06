package model;

public class Player extends Entity {

    public Player(String name, Role role) {
        super(name, 100, 1, role,1);
        setxPosition(0);
        setyPosition(0);

    }

    public String toString() {

        return getName() + " - " + getHealthPoints() + " - " + getRole();

    }

    /**
     * Descripcion: Permite "recuperar danio" al jugador modificando sus puntos de
     * vida
     * 
     * @param healing int, la curacion que recibe el jugador
     */
    public void heal(int healing) {

        setHealthPoints(getHealthPoints() + healing);

    }

    // Pending
    public void interact() {

    }

}
