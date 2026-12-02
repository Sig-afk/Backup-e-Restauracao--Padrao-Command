import java.util.ArrayList;
import java.util.List;

// Invoker: configura slots do controle remoto e registra comandos executados
public class RemoteControl {

    private final Command[] onCommands = new Command[7];
    private final Command[] offCommands = new Command[7];
    private final List<Command> history = new ArrayList<>();

    public void setCommand(int slot, Command on, Command off) {
        onCommands[slot] = on;
        offCommands[slot] = off;
    }

    public void pressOn(int slot) {
        execute(onCommands[slot]);
    }

    public void pressOff(int slot) {
        execute(offCommands[slot]);
    }

    public void execute(Command command) {
        if (command == null) {
            return;
        }
        command.execute();
        history.add(command);
    }

    public List<Command> getHistory() {
        return List.copyOf(history);
    }
}
