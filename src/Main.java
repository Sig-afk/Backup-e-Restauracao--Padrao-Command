import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {

    public static void main(String[] args) throws IOException {
        Path backup = Path.of("backup", "commands.ser");
        Files.deleteIfExists(backup);

        // 1. Dispositivos (Receivers) da residência
        var light = new Light("Sala");
        var tv = new TV("Sala");
        var sound = new Sound("Sala");
        var fan = new CeilingFan("Quarto");
        var garage = new GarageDoor();
        var hottub = new Hottub();
        var security = new SecurityControl();

        // 2. Controle remoto (Invoker) com slots e execução direta
        var remote = new RemoteControl(backup);
        remote.setCommand(0, new Commands.LightOn(light), new Commands.LightOff(light));
        remote.setCommand(1, new Commands.TvOn(tv), new Commands.TvOff(tv));
        remote.setCommand(2, new Commands.SoundOn(sound), new Commands.SoundOff(sound));
        remote.setCommand(3, new Commands.FanHigh(fan), new Commands.FanOff(fan));
        remote.setCommand(4, new Commands.GarageUp(garage), new Commands.GarageDown(garage));
        remote.setCommand(5, new Commands.HottubJetsOn(hottub), new Commands.HottubJetsOff(hottub));
        remote.setCommand(6, new Commands.SecurityArm(security), new Commands.SecurityDisarm(security));

        // 3. Uso normal antes da falha (cada ação chama store() em disco)
        System.out.println("=== Configurando casa antes da pane elétrica ===");
        remote.pressOn(0);
        remote.pressOn(1);
        remote.execute(new Commands.TvChannel(tv, 5));
        remote.execute(new Commands.TvVolume(tv, 18));
        remote.pressOn(2);
        remote.execute(new Commands.SoundCd(sound));
        remote.execute(new Commands.SoundVolume(sound, 12));
        remote.pressOn(3);
        remote.pressOn(4);
        remote.execute(new Commands.HottubTemp(hottub, 40));
        remote.execute(new Commands.HottubCirculate(hottub));
        remote.pressOn(5);
        remote.pressOn(6);

        System.out.println("Velocidade do ventilador (getSpeed): " + fan.getSpeed());
        System.out.println("Comandos salvos em disco: " + remote.getHistory().size());

        // 4. Pane elétrica: perda do estado em memória
        System.out.println("\n=== PANE ELÉTRICA! Estado em memória perdido ===");
        remote = null;

        // 5. Recuperação: recarrega com load() e reexecuta execute() na mesma ordem
        System.out.println("\n=== Restaurando via load() + execute() ===");
        var recoveredRemote = new RemoteControl(backup);
        List<Command> commands = recoveredRemote.load();
        for (Command cmd : commands) {
            cmd.execute();
        }
        System.out.println("Comandos restaurados: " + commands.size());
    }
}
