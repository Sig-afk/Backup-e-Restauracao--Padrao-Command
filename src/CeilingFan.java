import java.io.Serializable;

public class CeilingFan implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final int HIGH = 3, MEDIUM = 2, LOW = 1, OFF = 0;

    private final String local;
    private int speed = OFF;

    public CeilingFan(String local) {
        this.local = local;
    }

    public void high() {
        speed = HIGH;
        System.out.println("Ventilador (" + local + "): velocidade alta");
    }

    public void medium() {
        speed = MEDIUM;
        System.out.println("Ventilador (" + local + "): velocidade média");
    }

    public void low() {
        speed = LOW;
        System.out.println("Ventilador (" + local + "): velocidade baixa");
    }

    public void off() {
        speed = OFF;
        System.out.println("Ventilador (" + local + "): desligado");
    }

    public int getSpeed() {
        return speed;
    }
}
