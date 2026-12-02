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

## Prompt

Preciso resolver uma atividade de Padrões de Projeto em Java 17 aplicando o padrão Command para simular um sistema de Backup e Restauração de um controle remoto universal residencial após uma pane elétrica.

Requisitos da atividade:
- Implementar os 7 dispositivos do diagrama de classes com seus respectivos métodos:
  1. Light: on(), off()
  2. SecurityControl: arm(), disarm()
  3. GarageDoor: up(), down(), stop()
  4. Sound: on(), off(), setCd(), setDvd(), setRadio(), setVolume()
  5. TV: on(), off(), setInputChannel(), setVolume()
  6. CeilingFan: high(), medium(), low(), off(), getSpeed()
  7. Hottub: circulate(), jetsOn(), jetsOff(), setTemperature()
- Implementar os comandos concretos para cada dispositivo e o controle remoto (Invoker).
- Suportar recuperação após falha com store() (salvando o histórico ordenado de comandos em disco a cada execução) e load() (recarregando os objetos de comando para invocar execute() na mesma ordem).
- Manter o código e a simulação tão simples quanto possível, sem bibliotecas externas.

Como quero conduzir e documentar a solução:
- Em vez de me entregar a solução pronta de uma vez, me oriente em um passo a passo estruturado em etapas curtas e incrementais.
- Cada etapa deve corresponder a exatamente 1 commit curto no meu repositório Git, agrupando apenas ajustes correlatos para contar a história da construção da solução.
- O detalhamento técnico deve ficar registrado por meio de comentários concisos diretamente no código (explicando o porquê das decisões).