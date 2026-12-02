// Comandos concretos em Java 17 (records já são imutáveis e serializáveis com Command)
public final class Commands {

    private Commands() {
    }

    // Light
    public record LightOn(Light d) implements Command { public void execute() { d.on(); } }
    public record LightOff(Light d) implements Command { public void execute() { d.off(); } }

    // SecurityControl
    public record SecurityArm(SecurityControl d) implements Command { public void execute() { d.arm(); } }
    public record SecurityDisarm(SecurityControl d) implements Command { public void execute() { d.disarm(); } }

    // GarageDoor
    public record GarageUp(GarageDoor d) implements Command { public void execute() { d.up(); } }
    public record GarageDown(GarageDoor d) implements Command { public void execute() { d.down(); } }
    public record GarageStop(GarageDoor d) implements Command { public void execute() { d.stop(); } }

    // Sound
    public record SoundOn(Sound d) implements Command { public void execute() { d.on(); } }
    public record SoundOff(Sound d) implements Command { public void execute() { d.off(); } }
    public record SoundCd(Sound d) implements Command { public void execute() { d.setCd(); } }
    public record SoundDvd(Sound d) implements Command { public void execute() { d.setDvd(); } }
    public record SoundRadio(Sound d) implements Command { public void execute() { d.setRadio(); } }
    public record SoundVolume(Sound d, int vol) implements Command { public void execute() { d.setVolume(vol); } }

    // TV
    public record TvOn(TV d) implements Command { public void execute() { d.on(); } }
    public record TvOff(TV d) implements Command { public void execute() { d.off(); } }
    public record TvChannel(TV d, int canal) implements Command { public void execute() { d.setInputChannel(canal); } }
    public record TvVolume(TV d, int vol) implements Command { public void execute() { d.setVolume(vol); } }

    // CeilingFan
    public record FanHigh(CeilingFan d) implements Command { public void execute() { d.high(); } }
    public record FanMedium(CeilingFan d) implements Command { public void execute() { d.medium(); } }
    public record FanLow(CeilingFan d) implements Command { public void execute() { d.low(); } }
    public record FanOff(CeilingFan d) implements Command { public void execute() { d.off(); } }

    // Hottub
    public record HottubCirculate(Hottub d) implements Command { public void execute() { d.circulate(); } }
    public record HottubJetsOn(Hottub d) implements Command { public void execute() { d.jetsOn(); } }
    public record HottubJetsOff(Hottub d) implements Command { public void execute() { d.jetsOff(); } }
    public record HottubTemp(Hottub d, int temp) implements Command { public void execute() { d.setTemperature(temp); } }
}
