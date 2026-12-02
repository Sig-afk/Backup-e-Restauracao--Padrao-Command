import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

// Invoker: configura slots do controle remoto e persiste o histórico com store() e load()
public class RemoteControl {

    private static final Path DEFAULT_BACKUP = Path.of("backup", "commands.ser");

    private final Command[] onCommands = new Command[7];
    private final Command[] offCommands = new Command[7];
    private final List<Command> history = new ArrayList<>();
    private final Path backupPath;

    public RemoteControl() {
        this(DEFAULT_BACKUP);
    }

    public RemoteControl(Path backupPath) {
        this.backupPath = backupPath;
    }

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
        // Persiste após cada comando para garantir recuperação em caso de pane elétrica
        store();
    }

    public void store() {
        try {
            if (backupPath.getParent() != null) {
                Files.createDirectories(backupPath.getParent());
            }
            try (var out = new ObjectOutputStream(Files.newOutputStream(backupPath))) {
                out.writeObject(new ArrayList<>(history));
            }
        } catch (IOException e) {
            throw new IllegalStateException("Erro ao salvar backup em " + backupPath, e);
        }
    }

    @SuppressWarnings("unchecked")
    public List<Command> load() {
        if (Files.notExists(backupPath)) {
            return List.of();
        }
        try (var in = new ObjectInputStream(Files.newInputStream(backupPath))) {
            return (List<Command>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new IllegalStateException("Erro ao carregar backup de " + backupPath, e);
        }
    }

    public List<Command> getHistory() {
        return List.copyOf(history);
    }
}
