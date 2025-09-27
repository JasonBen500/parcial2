/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package parcial_2;

import java.util.Scanner;

/**
 *
 * @author PC
 */
public class SERIE1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner lector = new Scanner(System.in);
        int opc;
        do {
            System.out.println("------| OPERACIONES DE MATRICES |------");
            System.out.println("1. (2A)+(3B)");
            System.out.println("2. A-B");
            System.out.println("3. (4A)-(3B)");
            System.out.println("4. SALIR");
            opc = lector.nextInt();
            switch (opc) {
                case 1: {
                    System.out.println("---| (2A)+(3B) |---");
                    prim();
                    break;
                }
                case 2: {
                    System.out.println("---| A-B |---");
                    seg();
                    break;
                }
                case 3: {
                    System.out.println("---| (4A)-(3B) |---");
                    ter();
                    break;
                }
                case 4: {
                    System.out.println("SALIENDO...");
                    break;
                }
                default: {
                    System.out.println("NO EXISTE ESA OPCION, INTENTELO DE NUEVO");
                }
            }
        } while (opc != 4);
    }

    public static void prim() {
        Scanner lector = new Scanner(System.in);
        int[][] A = new int[2][3];
        int[][] B = new int[2][3];
        int i, j;
        String preg;
        do {
            System.out.println("Ingrese los valores de la matríz A: ");
            for (i = 0; i < 2; i++) {
                for (j = 0; j < 3; j++) {
                    A[i][j] = lector.nextInt();
                }
            }
            System.out.println("Ingrese los valores de la matriz B: ");
            for (i = 0; i < 2; i++) {
                for (j = 0; j < 3; j++) {
                    B[i][j] = lector.nextInt();
                }
            }
            System.out.println("OPERANDO...");
            System.out.println("El resultado es: ");
            for (i = 0; i < 2; i++) {
                for (j = 0; j < 3; j++) {
                    System.out.println("| " + ((2 * A[i][j]) + (3 * B[i][j])) + " |");
                }
            }
            System.out.println("¿Desea seguir en esta opcion?");
            preg = lector.next().toUpperCase();
        } while (preg.equals("SI"));
    }

    public static void seg() {
        Scanner lector = new Scanner(System.in);
        int[][] A = new int[2][3];
        int[][] B = new int[2][3];
        int i, j;
        String preg;
        do {
            System.out.println("Ingrese los valores de la matríz A: ");
            for (i = 0; i < 2; i++) {
                for (j = 0; j < 3; j++) {
                    A[i][j] = lector.nextInt();
                }
            }
            System.out.println("Ingrese los valores de la matríz B: ");
            for (i = 0; i < 2; i++) {
                for (j = 0; j < 3; j++) {
                    B[i][j] = lector.nextInt();
                }
            }
            System.out.println("OPERANDO...");
            System.out.println("El resultado es: ");
            for (i = 0; i < 2; i++) {
                for (j = 0; j < 3; j++) {
                    System.out.println("| " + (A[i][j] - B[i][j]) + " |");
                }
            }
            System.out.println("¿Continuar en esta opcion?");
            preg = lector.next().toUpperCase();
        } while (preg.equals("SI"));
    }

    public static void ter() {
        Scanner lector = new Scanner(System.in);
        int[][] A = new int[2][3];
        int[][] B = new int[2][3];
        int i, j;
        String preg;
        do {
            System.out.println("Ingrese los valores de la matríz A: ");
            for (i = 0; i < 2; i++) {
                for (j = 0; j < 3; j++) {
                    A[i][j] = lector.nextInt();
                }
            }
            System.out.println("Ingrese los valores de la matríz B: ");
            for (i = 0; i < 2; i++) {
                for (j = 0; j < 3; j++) {
                    B[i][j] = lector.nextInt();
                }
            }
            System.out.println("OPERANDO...");
            System.out.println("El resultado es: ");
            for (i = 0; i < 2; i++) {
                for (j = 0; j < 3; j++) {
                    System.out.println("| " + ((4 * A[i][j]) - (3 * B[i][j])) + " |");
                }
            }
            System.out.println("¿Continuar en esta opción?");
            preg = lector.next().toUpperCase();
        } while (preg.equals("SI"));
    }
    }
    
