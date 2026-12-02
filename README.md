# Backup-e-Restauracao--Padrao-Command

Atividade de Padrões de Projeto em **Java 17** aplicando o **Padrão Command** para simular o controle remoto universal de uma residência com backup em disco (`store()`) e restauração após pane elétrica (`load()`).

## Arquitetura e Decisões de Projeto

- **Contrato `Command` Serializável:** `Command` estende `Serializable` com `execute()`, permitindo salvar e recarregar comandos configurados com seus receptores e parâmetros.
- **Dispositivos e Comandos Simples:** Os 7 dispositivos do diagrama (`Light`, `SecurityControl`, `GarageDoor`, `Sound`, `TV`, `CeilingFan` e `Hottub`) são encapsulados por *records* em `Commands.java`.
- **Controle Remoto (`RemoteControl`):** Cada ação executada é registrada no histórico e gravada em `backup/commands.ser` via `store()`. Após uma falha, `load()` recarrega os comandos na ordem original para reexecutar `execute()`.

## Como Compilar e Executar (Java 17)

```bash
javac -d bin src/*.java
java -cp bin Main
```
