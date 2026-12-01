import java.io.Serializable;

public class Light implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String local;

    public Light(String local) {
        this.local = local;
    }

    public void on() {
        System.out.println("Luz (" + local + "): ligada");
    }

    public void off() {
        System.out.println("Luz (" + local + "): desligada");
    }
}
