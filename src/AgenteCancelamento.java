public class AgenteCancelamento extends Thread {
    private Onibus onibus;

    public AgenteCancelamento(Onibus onibus) {
        this.onibus = onibus;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(1000);
        } catch (Exception e) {}

        onibus.cancelarAssento();
    }
}
