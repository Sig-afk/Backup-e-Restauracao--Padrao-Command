import java.io.Serializable;

public class Sound implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String local;

    public Sound(String local) {
        this.local = local;
    }

    public void on() {
        System.out.println("Som (" + local + "): ligado");
    }

    public void off() {
        System.out.println("Som (" + local + "): desligado");
    }

    public void setCd() {
        System.out.println("Som (" + local + "): modo CD");
    }

    public void setDvd() {
        System.out.println("Som (" + local + "): modo DVD");
    }

    public void setRadio() {
        System.out.println("Som (" + local + "): modo Rádio");
    }

    public void setVolume(int volume) {
        System.out.println("Som (" + local + "): volume " + volume);
    }
}
