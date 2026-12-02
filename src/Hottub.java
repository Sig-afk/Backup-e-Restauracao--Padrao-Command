import java.io.Serializable;

public class Hottub implements Serializable {
    private static final long serialVersionUID = 1L;

    public void circulate() {
        System.out.println("Hidromassagem: circulando água");
    }

    public void jetsOn() {
        System.out.println("Hidromassagem: jatos ligados");
    }

    public void jetsOff() {
        System.out.println("Hidromassagem: jatos desligados");
    }

    public void setTemperature(int temperatura) {
        System.out.println("Hidromassagem: temperatura " + temperatura + "°C");
    }
}
