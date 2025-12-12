public class Onibus {
    private int assentosDisponiveis = 5;

    void reservarAssento(String agente) {
        synchronized (this) {
            System.out.println("O agente " + agente + " verificou os assentos disponiveis");
            while (this.assentosDisponiveis == 0) {
                System.out.println("O agente " + agente + " está esperando um cancelamento...");
                try {
                    wait();
                } catch (Exception e) {}
            }


            try {
                Thread.sleep(100);
            } catch (Exception e) {}

            this.assentosDisponiveis--;
            System.out.println("O agente " + agente + " vendeu um assento, restam " + this.assentosDisponiveis);
        }
    }

    void cancelarAssento() {
        synchronized (this) {
            assentosDisponiveis++;
            System.out.println("Uma passagem foi cancelada...");
            notify();
        }
    }
}
