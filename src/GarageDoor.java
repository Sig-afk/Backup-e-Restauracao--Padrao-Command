import java.io.Serializable;

public class GarageDoor implements Serializable {
    private static final long serialVersionUID = 1L;

    public void up() {
        System.out.println("Garagem: portão aberto");
    }

    public void down() {
        System.out.println("Garagem: portão fechado");
    }

    public void stop() {
        System.out.println("Garagem: portão parado");
    }
}
