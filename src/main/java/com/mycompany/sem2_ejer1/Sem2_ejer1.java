/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sem2_ejer1;

/**
 *
 * @author andres andrade
 * 1.	Elabore un programa que forme dos arreglos de N dimensiones (N se ingresa por teclado). 
 * El primero contiene los números de cédula de estudiantes que reprobaron la asignatura de “MATEMATICA” 
 * y el segundo contiene los números de cédula de estudiantes que reprobaron la asignatura de “INGLES”. 
 * Partiendo de los dos vectores, se debe formar un tercero que contenga el código de estudiantes que reprobaron las dos materias.
 * Al finalizar se debe imprimir los tres vectores.
 */
import java.util.Scanner;
public class Sem2_ejer1 {

   public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicitar tamaño de los arreglos
        System.out.print("Ingrese el numero de estudiantes: ");
        int N = scanner.nextInt();

        int[] cedulasMatematica = new int[N];
        int[] cedulasIngles = new int[N];
        int[] reprobadosAmbas = new int[N]; 
        int contadorReprobados = 0;

        // Ingresar cédulas de estudiantes que reprobaron Matemática
        System.out.println("Ingrese las cedulas de los estudiantes que reprobaron Matematicas:");
        for (int i = 0; i < N; i++) {
            System.out.print("Cedula " + (i + 1) + ": ");
            cedulasMatematica[i] = scanner.nextInt();
        }

        // Ingresar cédulas de estudiantes que reprobaron Inglés
        System.out.println("Ingrese las cedulas de los estudiantes que reprobaron Ingles:");
        for (int i = 0; i < N; i++) {
            System.out.print("Cedula " + (i + 1) + ": ");
            cedulasIngles[i] = scanner.nextInt();
        }

        // Arreglo de estudiantes que reprobaron ambas materias
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (cedulasMatematica[i] == cedulasIngles[j]) {
                    reprobadosAmbas[contadorReprobados] = cedulasMatematica[i];
                    contadorReprobados++;
                    break; // Para evitar duplicados en caso de cédulas repetidas
                }
            }
        }

        // Imprimir
        System.out.println("\nEstudiantes que reprobaron Matematicas:");
        for (int i = 0; i < N; i++) {
            System.out.print(cedulasMatematica[i] + " ");
        }

        System.out.println("\nEstudiantes que reprobaron Ingles:");
        for (int i = 0; i < N; i++) {
            System.out.print(cedulasIngles[i] + " ");
        }

        System.out.println("\nEstudiantes que reprobaron ambas materias:");
        for (int i = 0; i < contadorReprobados; i++) {
            System.out.print(reprobadosAmbas[i] + " ");
        }
        System.out.println();

        scanner.close();
    }
    
    
}
