/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_13_problema_2;

import java.util.Scanner;

/**
 *
 * @author paola
 */
public class EVA3_13_PROBLEMA_2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner captu = new Scanner(System.in);
        int valores[] = new int [10];
        
        for (int i = 0; i < valores.length; i++) {
            valores[i] = (int)(Math.random() * 100);
            System.out.print("[" + valores[i] + "]");
        }
        System.out.println("");
        int mayor = valores[0];
        int menor = valores[0];
        
        for (int i = 0; i < valores.length; i++) {
            if (valores[i] > mayor){
                mayor = valores[i];
            }
            if (valores[i] < menor);
            menor = valores[i];
        }
        System.out.println("MAYOR: " + mayor);
        System.out.println("MENOR: " + menor);
    }
    
}
