import java.util.concurrent.Semaphore;

public class AgenteVenda extends Thread {
    private Onibus onibus;
    private String nome;
    private Semaphore semaphore;

    public AgenteVenda(Onibus onibus, Semaphore semaphore, String nome) {
        this.onibus = onibus;
        this.nome = nome;
        this.semaphore = semaphore;
    }

    @Override
    public void run() {
        try {
            this.semaphore.acquire();

            System.out.println("Agente " + this.nome + " entrou no servidor...");
            this.onibus.reservarAssento(this.nome);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            System.out.println("Agente " + this.nome + " saiu do servidor...");
            this.semaphore.release();
        }
    }
}
