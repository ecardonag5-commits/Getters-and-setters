package Encapsulacion;

public class CuentaBancaria {
    private String titular;
    private double saldo;
    private int pin;

    public void setPin(int pin) {
        this.pin = pin;
    }

    public void retirar(double monto, int pinIngresado) {
        if (pinIngresado == pin) {
            if (monto <= saldo) {
                saldo -= monto;
                System.out.println("Retiro exitoso");
            } else {
                System.out.println("Saldo insuficiente");
            }
        } else {
            System.out.println("PIN incorrecto");
        }
    }
}
