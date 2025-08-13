package CunetaDeBanco;

import java.util.ArrayList;
import java.util.Scanner;

public class CuentaBancaria {
    String nombreTitular;
    String numeroCuenta;
    Integer saldo;

    CuentaBancaria(String nombreTitular, String numeroCuenta, Integer saldo) {
        this.nombreTitular = nombreTitular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    static ArrayList<CuentaBancaria> cuentas = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        menu();
    }

    public static void consultarCuenta() {
        System.out.println("--------------------------------------------");
        System.out.print("Ingrese el número de cuenta: ");
        scanner.nextLine();
        String numeroCuenta = scanner.nextLine();
        Integer indice = buscarIndice(numeroCuenta);
        if (indice == -1) {
            System.out.println("No se encontró una cuenta con ese número.");
        } else {
            CuentaBancaria cuenta = cuentas.get(indice);
            System.out.println("Número de cuenta: " + cuenta.numeroCuenta +
                    "\nNombre del titular: " + cuenta.nombreTitular +
                    "\nSaldo actual: $" + cuenta.saldo);
        }
        System.out.println("--------------------------------------------");
    }

    public static void depositar() {
        System.out.print("¿Cuánto deseas depositar?: ");
        Integer monto = scanner.nextInt();
        if (monto <= 0) {
            System.out.println("El monto debe ser mayor que cero.");
            return;
        }
        System.out.print("Número de cuenta para depositar: ");
        scanner.nextLine();
        String numeroCuenta = scanner.nextLine();
        Integer indice = buscarIndice(numeroCuenta);
        if (indice == -1) {
            System.out.println("No se encontró una cuenta con ese número.");
        } else {
            CuentaBancaria cuenta = cuentas.get(indice);
            cuenta.saldo += monto;
            System.out.println("Se depositaron $" + monto + " a la cuenta de " + cuenta.nombreTitular +
                    ". Saldo actual: $" + cuenta.saldo);
        }
    }

    public static void retirar() {
        System.out.print("¿Cuánto deseas retirar?: ");
        Integer monto = scanner.nextInt();
        if (monto <= 0) {
            System.out.println("El monto debe ser mayor que cero.");
            return;
        }
        System.out.print("Número de cuenta para retirar: ");
        scanner.nextLine();
        String numeroCuenta = scanner.nextLine();
        Integer indice = buscarIndice(numeroCuenta);
        if (indice == -1) {
            System.out.println("No se encontró una cuenta con ese número.");
        } else {
            CuentaBancaria cuenta = cuentas.get(indice);
            if (cuenta.saldo == 0) {
                System.out.println("No tienes saldo disponible.");
            } else if (monto > cuenta.saldo) {
                System.out.println("Fondos insuficientes. Saldo actual: $" + cuenta.saldo);
            } else {
                cuenta.saldo -= monto;
                System.out.println("Retiraste $" + monto + " de la cuenta de " + cuenta.nombreTitular +
                        ". Saldo actual: $" + cuenta.saldo);
            }
        }
    }

    public static void transferirSaldo() {
        System.out.print("Número de cuenta origen: ");
        scanner.nextLine();
        String cuentaOrigen = scanner.nextLine();
        System.out.print("Número de cuenta destino: ");
        String cuentaDestino = scanner.nextLine();
        System.out.print("Monto a transferir: ");
        Integer monto = scanner.nextInt();
        if (monto <= 0) {
            System.out.println("El monto debe ser mayor que cero.");
            return;
        }
        Integer indiceOrigen = buscarIndice(cuentaOrigen);
        Integer indiceDestino = buscarIndice(cuentaDestino);
        if (indiceOrigen == -1) {
            System.out.println("No se encontró la cuenta de origen.");
            return;
        }
        if (indiceDestino == -1) {
            System.out.println("No se encontró la cuenta de destino.");
            return;
        }
        CuentaBancaria origen = cuentas.get(indiceOrigen);
        CuentaBancaria destino = cuentas.get(indiceDestino);
        if (origen.saldo < monto) {
            System.out.println("Saldo insuficiente en la cuenta de origen.");
        } else {
            origen.saldo -= monto;
            destino.saldo += monto;
            System.out.println("Se transfirieron $" + monto + " de " + origen.nombreTitular +
                    " a " + destino.nombreTitular);
        }
    }

    public static void agregarCuenta() {
        System.out.println("Ingrese los siguientes datos:");
        scanner.nextLine();
        System.out.print("Nombre del titular: ");
        String nombre = scanner.nextLine();
        System.out.print("Número de cuenta: ");
        String numero = scanner.nextLine();
        System.out.print("Saldo inicial: ");
        Integer saldoInicial = scanner.nextInt();
        if (saldoInicial < 0) {
            System.out.println("El saldo inicial no puede ser negativo.");
            return;
        }
        CuentaBancaria nuevaCuenta = new CuentaBancaria(nombre, numero, saldoInicial);
        cuentas.add(nuevaCuenta);
        System.out.println("Cuenta creada exitosamente.");
    }

    public static void mostrarCuentas() {
        System.out.println("Lista de cuentas registradas:");
        for (CuentaBancaria cuenta : cuentas) {
            System.out.println("Titular: " + cuenta.nombreTitular +
                    " | Nº Cuenta: " + cuenta.numeroCuenta +
                    " | Saldo: $" + cuenta.saldo);
        }
        System.out.println("--------------------------------------------");
    }

    public static Integer buscarIndice(String numeroCuenta) {
        for (int i = 0; i < cuentas.size(); i++) {
            if (cuentas.get(i).numeroCuenta.equals(numeroCuenta)) {
                return i;
            }
        }
        return -1;
    }

    public static void menu() {
        while (true) {
            System.out.println("\nBienvenido a Balance - Tu banco de confianza");
            System.out.println("1) Consultar cuenta");
            System.out.println("2) Depositar");
            System.out.println("3) Retirar");
            System.out.println("4) Transferir saldo");
            System.out.println("5) Agregar nueva cuenta");
            System.out.println("6) Mostrar todas las cuentas");
            System.out.println("7) Salir");
            System.out.print("Seleccione una opción: ");
            Integer opcion = scanner.nextInt();

            switch (opcion) {
                case 1 -> consultarCuenta();
                case 2 -> depositar();
                case 3 -> retirar();
                case 4 -> transferirSaldo();
                case 5 -> agregarCuenta();
                case 6 -> mostrarCuentas();
                case 7 -> {
                    System.out.println("Gracias por usar nuestro sistema. ¡Hasta luego!");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Opción inválida. Intente de nuevo.");
            }
        }
    }
}