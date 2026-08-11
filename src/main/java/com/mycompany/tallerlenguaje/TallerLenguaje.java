/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tallerlenguaje;

/**
 *
 * @author user
 */
import java.util.Scanner;
import java.util.Random;

public class TallerLenguaje {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

       /* Ejercicio 1
        */
      
        System.out.println("Clasificador de triangulos");
        System.out.print("Ingrese el lado A: ");
        float ladoA = scanner.nextFloat();
        System.out.print("Ingrese el lado B: ");
        float ladoB = scanner.nextFloat();
        System.out.print("Ingrese el lado C: ");
        float ladoC = scanner.nextFloat();

        // Validar desigualdad triangular
        if ((ladoA + ladoB > ladoC) && (ladoA + ladoC > ladoB) && (ladoB + ladoC > ladoA)) {
            System.out.println("Los lados ingresados forman un triángulo válido.");
            
            if (ladoA == ladoB && ladoB == ladoC) {
                System.out.println("Tipo de triángulo: Equilátero.");
            } 
            else if (ladoA == ladoB || ladoA == ladoC || ladoB == ladoC) {
                System.out.println("Tipo de triángulo: Isósceles.");
            } 
            else {
                System.out.println("Tipo de triángulo: Escaleno.");
            }
        } else {
            System.out.println("Error: Los valores ingresados no pueden formar un triángulo.");
        }


        // Validacion de la contraseña
        System.out.println("Ejercicio 2");
        scanner.nextLine(); // Limpiar buffer de entrada
        System.out.print("Ingrese una contraseña a evaluar: ");
        String contrasena = scanner.nextLine();

        boolean tieneLongitud = contrasena.length() >= 8;
        boolean tieneMayuscula = false;
        boolean tieneDigito = false;
        boolean tieneEspecial = false;

        String caracteresEspeciales = "!@#$%^&*";

        int i = 0;
        while (i < contrasena.length()) {
            char c = contrasena.charAt(i);

            if (Character.isUpperCase(c)) {
                tieneMayuscula = true;
            }
            if (Character.isDigit(c)) {
                tieneDigito = true;
            }
            if (caracteresEspeciales.indexOf(c) != -1) {
                tieneEspecial = true;
            }
            i++;
        }

        System.out.println("\nResultado de la validación:");
        System.out.println("- Mínimo 8 caracteres: " + (tieneLongitud ? "Cumplido" : "No cumplido"));
        System.out.println("- Al menos una mayúscula: " + (tieneMayuscula ? "Cumplido" : "No cumplido"));
        System.out.println("- Al menos un dígito: " + (tieneDigito ? "Cumplido" : "No cumplido"));
        System.out.println("- Al menos un carácter especial (!@#$%^&*): " + (tieneEspecial ? "Cumplido" : "No cumplido"));


        // Ejercicio 3
        System.out.println("Cajero");
        double saldo = 500000;
        int retirosRealizados = 0;
        int opcion = 0;

        while (opcion != 4) {
            System.out.println("\n--- Menú Cajero ---");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Consignar dinero");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();

            if (opcion == 1) {
                System.out.println("Su saldo actual es: $" + saldo);
            } else if (opcion == 2) {
                if (retirosRealizados >= 3) {
                    System.out.println("Error: Ha alcanzado el límite diario de 3 retiros.");
                } else {
                    System.out.print("Ingrese el monto a retirar: $");
                    double montoRetiro = scanner.nextDouble();

                    if (montoRetiro <= 0) {
                        System.out.println("Error: El monto debe ser mayor a 0.");
                    } else if (montoRetiro > saldo) {
                        System.out.println("Error: Fondos insuficientes. Su saldo es $" + saldo);
                    } else {
                        saldo -= montoRetiro;
                        retirosRealizados++;
                        System.out.println("Retiro exitoso. Saldo restante: $" + saldo);
                        System.out.println("Retiros realizados hoy: " + retirosRealizados + "/3");
                    }
                }
            } else if (opcion == 3) {
                System.out.print("Ingrese el monto a consignar: $");
                double montoConsignacion = scanner.nextDouble();

                if (montoConsignacion <= 0) {
                    System.out.println("Error: El monto debe ser mayor a 0.");
                } else {
                    saldo += montoConsignacion;
                    System.out.println("Consignación exitosa. Nuevo saldo: $" + saldo);
                }
            } else if (opcion == 4) {
                System.out.println("Gracias por utilizar el cajero automático.");
            } else {
                System.out.println("Opción no válida. Intente nuevamente.");
            }
        }


        // Ejercicio 4
        System.out.println("\nPíramide");
        System.out.print("Ingrese la altura (n): ");
        int n = scanner.nextInt();

        System.out.println("\nPirámide Normal:");
        for (int fila = 1; fila <= n; fila++) {
            // Imprimir espacios de alineación para centrar
            for (int espacios = 1; espacios <= n - fila; espacios++) {
                System.out.print(" ");
            }
            // Imprimir números
            for (int col = 1; col <= fila; col++) {
                System.out.print(col + " ");
            }
            System.out.println();
        }

        System.out.println("\nPirámide Invertida:");
        for (int fila = n; fila >= 1; fila--) {
            // Imprimir espacios de alineación para centrar
            for (int espacios = 1; espacios <= n - fila; espacios++) {
                System.out.print(" ");
            }
            // Imprimir números
            for (int col = 1; col <= fila; col++) {
                System.out.print(col + " ");
            }
            System.out.println();
        }


        // Ejercicio 5
        System.out.println("\nAdivinanza");
        Random random = new Random();
        int numeroSecreto = random.nextInt(100) + 1; // Genera entre 1 y 100
        int intentosMaximos = 7;
        int intentoActual = 1;
        boolean adivino = false;

        System.out.println("He pensado un número entre 1 y 100. Tienes 7 intentos para adivinarlo.");

        while (intentoActual <= intentosMaximos && !adivino) {
            System.out.print("\nIntento " + intentoActual + "/" + intentosMaximos + " - Ingrese un número: ");
            int numeroUsuario = scanner.nextInt();

            if (numeroUsuario == numeroSecreto) {
                adivino = true;
                System.out.println("¡Correcto! Has adivinado el número en " + intentoActual + " intento(s).");
            } else if (numeroUsuario > numeroSecreto) {
                System.out.println("Muy alto.");
            } else { // Si es menor
                int diferencia = numeroSecreto - numeroUsuario;
                if (diferencia > 10) {
                    System.out.println("Muy frío (estás a más de 10 unidades).");
                } else {
                    System.out.println("Muy caliente (estás a 10 o menos unidades).");
                }
            }

            intentoActual++;
        }

        if (!adivino) {
            System.out.println("\nTe has quedado sin intentos. El número secreto era: " + numeroSecreto);
        }

        scanner.close();
    }
}
