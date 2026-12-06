// 1. Clase Base
class TipoModem {
    // Clase base para la jerarquía
}

// 2. Clases derivadas (Especializaciones)
class Hayes extends TipoModem {}
class Courier extends TipoModem {}
class Ernie extends TipoModem {}

// 3. Clase Principal con la lógica de control
public class MainModem {

    public void Main() {
        // Ejecución de las conexiones
        logOn(new Hayes(), "23-45-78", "jose", "admin1a");
        logOn(new Courier(), "48-89-26", "luis", "admin1b");
        logOn(new Ernie(), "78-59-12", "jose", "admin1c");
    }

    public void logOn(TipoModem m, String pno, String user, String pw) {
        // Verificación manual de tipos (Violación de OCP)
        if (m.getClass() == Hayes.class) {
            dialHayes((Hayes) m, pno);
        }

        if (m.getClass() == Courier.class) {
            dialCourier((Courier) m, pno);
        }

        if (m.getClass() == Ernie.class) {
            dialErnie((Ernie) m, pno);
        }
    }

    private void dialHayes(Hayes m, String pno) {
        System.out.println("Dialing Hayes to: " + pno);
    }

    private void dialErnie(Ernie m, String pno) {
        System.out.println("Dialing Ernie to: " + pno);
    }

    private void dialCourier(Courier m, String pno) {
        System.out.println("Dialing Courier to: " + pno);
    }

    public static void main(String[] args) {
        // Iniciamos la aplicación
        new MainModem().Main();
    }
}

