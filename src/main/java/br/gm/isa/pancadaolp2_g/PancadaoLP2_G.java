/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package br.gm.isa.pancadaolp2_g;

import java.util.Scanner;

/**
 *
 * @author DIGM1A
 */
public class PancadaoLP2_G {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        Scanner teclado = new Scanner(System.in);

        int num1;
        int num2;
        int num3;

        System.out.printf("Informe 3 numeros para ordenar de forma  decrescente");

        System.out.printf("\nInforme numero 1:");
        num1 = teclado.nextInt();

        System.out.printf("Informe numero 2:");
        num2 = teclado.nextInt();

        System.out.printf("Informe numero 3:");
        num3 = teclado.nextInt();

        if (num1 < num2 && num1 < num3) {

            if (num2 < num3) {

                System.out.printf("Decrescente: %d %d %d", num1, num2, num3);

            } else {

                System.out.printf("Decrescente: %d %d %d", num1, num3, num1);

            }
        }
        else if (num2 < num1 && num2 < num3) {

                if (num3 < num1) {

                    System.out.printf("Decrescente: %d %d %d", num2, num3, num1);

                } else {

                    System.out.printf("Decrescente: %d %d %d", num2, num1, num3);

                }

        }
        else if (num3 < num1 && num3 < num2) {

                if (num1 < num2) {

                    System.out.printf("Decrescente: %d %d %d", num3, num1, num2);

                } else {
                    System.out.printf("Decrescente: %d %d %d", num3, num2, num1);
                }
            }       
        
        
    }
}
