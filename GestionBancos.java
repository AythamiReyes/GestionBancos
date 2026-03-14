import java.util.Scanner;
import java.util.Random;

/**
* @autor AythamiReyes
*/

class Cuenta {
    private String titular;
    private double saldo;

    public Cuenta(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public void ingresar(double cantidad) {
        saldo += cantidad;
        System.out.println(titular + " ingresa " + cantidad + "€. Nuevo saldo:" + saldo + "€");
    }

    public void retirar(double cantidad) {
        if (cantidad <= saldo) {
            saldo -= cantidad;
            System.out.println(titular + " retira " + cantidad + "€. Nuevo saldo:" + saldo + "€");
        } else {
            System.out.println("Saldo insuficiente para retirar " + cantidad + "€ de " + titular);
        }
    }

    public void transferir(Cuenta destino, double cantidad) {
        if (cantidad <= saldo) {
            saldo -= cantidad;
            destino.saldo += cantidad;
            System.out.println(titular + " transfiere " + cantidad + "€ a " + destino.titular);
            System.out.println("Nuevo saldo de " + titular + ": " + saldo);
            System.out.println("Nuevo saldo de " + destino.titular + ": " + destino.saldo);
        } else {
            System.out.println("Saldo insuficiente para transferir " + cantidad + "€");
        }
    }

    public double getSaldo() {
        return saldo;
    }
}

public class GestionBancos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        Cuenta cuenta1 = new Cuenta("Aythami Reyes", 1000);
        Cuenta cuenta2 = new Cuenta("Juan Perez", 500);

        for (int i = 0; i < 5; i++) {
            int operacion = random.nextInt(4);

            switch (operacion) {
                case 0:
                    System.out.println("Consultar saldo de las cuentas:");
                    System.out.println("Saldo cuenta1: " + cuenta1.getSaldo() + "€");
                    System.out.println("Saldo cuenta2: " + cuenta2.getSaldo() + "€");
                    break;
                case 1:
                    System.out.println("Cantidad a ingresar en la cuenta");
                    double ingreso = scanner.nextDouble();
                    cuenta1.ingresar(ingreso);
                    break;
                case 2:
                    System.out.println("Cantidad a retirar en la cuenta");
                    double retiro = scanner.nextDouble();
                    cuenta1.retirar(retiro);
                    break;
                case 3:
                    System.out.println("Cantidad a transferir en la cuenta");
                    double transferencia = scanner.nextDouble();
                    cuenta1.transferir(cuenta2, transferencia);
                    break;
                default:
                    System.out.println("Operación no válida");
                    break;
            }
            System.out.println("-----------------------------");
        }
        scanner.close();
    }
}