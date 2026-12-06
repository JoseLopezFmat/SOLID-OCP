// 1. Definimos la Interfaz (El contrato común)
interface Modem {
    void dial(String pno);
    void send(char c);
    char recv();
}

// 2. Implementaciones concretas (Cada módem sabe cómo marcar)
class Hayes implements Modem {
    @Override
    public void dial(String pno) {
        System.out.println("Dial Hayes to " + pno);
    }
    @Override
    public void send(char c) {}
    @Override
    public char recv() { return 0; }
}

class Ernies implements Modem {
    @Override
    public void dial(String pno) {
        System.out.println("Dial Ernies to " + pno);
    }
    @Override
    public void send(char c) {}
    @Override
    public char recv() { return 0; }
}

class Courrier implements Modem {
    @Override
    public void dial(String pno) {
        System.out.println("Dial Courrier to " + pno);
    }
    @Override
    public void send(char c) {}
    @Override
    public char recv() { return 0; }
}

// 3. Clase Principal (Cliente)
public class MainModemOCP {

    public void Main() {
        // Polimorfismo en acción: 'm' cambia de forma pero la llamada es la misma
        Modem m;

        m = new Hayes();
        logOn(m, "23-45-78", "jose", "admin1a");

        m = new Ernies();
        logOn(m, "48-89-26", "luis", "admin1b");

        m = new Courrier();
        logOn(m, "78-59-12", "jose", "admin1c");
    }

    // Método que cumple OCP: No necesita saber qué marca de módem es.
    public void logOn(Modem m, String pno, String user, String pw) {
        m.dial(pno);
    }

    public static void main(String[] args) {
        new MainModemOCP().Main();
    }
}