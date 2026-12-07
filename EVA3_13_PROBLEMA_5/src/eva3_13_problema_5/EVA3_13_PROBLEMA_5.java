/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_13_problema_5;

import java.util.Scanner;

/**
 *
 * @author paola
 */
public class EVA3_13_PROBLEMA_5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String[] ciudades = {"Chihuahua", "Cuauhtémoc", "Juárez", "Sonora", "Madera"};
        double[][] temperaturas = new double[5][7];
        
        for (int i = 0; i < 5; i++) {
            System.out.println("Ciudad: " + ciudades[i]);
            for (int j = 0; j < 7; j++) {
                temperaturas[i][j] = capturarDouble("Temperatura del día " + (j + 1) + ":");
            }
        }
        
        System.out.println("\n-----RESULTDOS-----");
        for (int i = 0; i < 5; i++) {
            double suma = 0;
            for (int j = 0; j < 7; j++) {
                suma = suma + temperaturas[i][j];
            }
            double promedio = suma / 7;
            System.out.println(ciudades[i] + " - Promedio: " + promedio);
        }
    }
     public static double capturarDouble(String mensaje){
         Scanner captu = new Scanner(System.in);
         System.out.println(mensaje);
         return captu.nextDouble();
     }
}
