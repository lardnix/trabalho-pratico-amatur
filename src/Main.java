import java.util.concurrent.Semaphore;

public class Main {
    public static void main(String[] args) {
        Onibus onibus = new Onibus();
        Semaphore semaphore = new Semaphore(3);

        for (int i = 1; i <= 7; i++) {
            new AgenteVenda(onibus, semaphore, "Agente_" + i).start();
        }

        new AgenteCancelamento(onibus).start();
        new AgenteCancelamento(onibus).start();
    }
}
