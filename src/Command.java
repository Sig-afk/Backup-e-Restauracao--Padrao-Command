import java.io.Serializable;

// Contrato base do padrão Command; estende Serializable para permitir store() e load() em disco
public interface Command extends Serializable {
    void execute();
}
