import java.io.Serializable;

public class TV implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String local;

    public TV(String local) {
        this.local = local;
    }

    public void on() {
        System.out.println("TV (" + local + "): ligada");
    }

    public void off() {
        System.out.println("TV (" + local + "): desligada");
    }

    public void setInputChannel(int canal) {
        System.out.println("TV (" + local + "): canal " + canal);
    }

    public void setVolume(int volume) {
        System.out.println("TV (" + local + "): volume " + volume);
    }
}
