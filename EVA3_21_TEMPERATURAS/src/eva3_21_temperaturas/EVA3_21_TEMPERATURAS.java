/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_21_temperaturas;

import java.util.Scanner;

/**
 *
 * @author paola
 */
public class EVA3_21_TEMPERATURAS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        double centi = capturarTemp("Captura los grados centigrados");
        //USO EL VALOR, PERO NO LO GUARDO
        System.out.println(centi + " °C = " + convertirCaF(centi) + " °F");
        
        System.out.println("Grados Fahrenheit: ");
        double fahrenheit = capturarTemp("Captura los grados fahrenheit");
        System.out.println(fahrenheit + " °F = " + convertirFaC(fahrenheit) + " °C");
        
        System.out.println("Grados Kelvin: ");
        double centig = capturarTemp("Captura los grados centigrados");
        System.out.println(centig + " °K = " + convertirCaK(centi) + " °K");
        
    }
    
    public static double convertirCaF(double centi){
        double resu1 = centi * 1.8 + 32;
        return resu1;
    }
     
    public static double convertirFaC(double fahrenheit){
        double resu = (fahrenheit - 32 / 1.8);
        return resu;
    }
    
    public static double convertirCaK(double centig){
        double resu = (centig + 273.15);
        return resu;
    }
    
    public static double capturarTemp(String mensaje){
        Scanner captu = new Scanner(System.in);
        System.out.println(mensaje);
        double valor = captu.nextDouble();
        return valor;
        
    }
    
}
