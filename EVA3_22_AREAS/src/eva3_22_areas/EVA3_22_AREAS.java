/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_22_areas;

import java.util.Scanner;

/**
 *
 * @author paola
 */
public class EVA3_22_AREAS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int valor;
        String[] menu = {"Círculo = 1", "Rectángulo = 2", "Triángulo = 3", "Salir = 4"};
        do{
            System.out.println("+++++++MENÚ FÓRMULAS+++++++");
            imprimir(menu);
            valor = capturarEntero("Selecciona la opción");
            switch(valor){
                case 1: //círculo
                    circulo();
                    break;
                case 2: //rectángulo
                    rectangulo();
                    break;
                case 3: //triángulo
                    triangulo();
                    break;
                    
            }
        }while(valor != 4);
    }
    
    public static void imprimir(String[] arreglo){
        for (int i = 0; i < arreglo.length; i++) {
            System.out.println(arreglo[i]);
        }
    }    
    public static int capturarEntero(String mensaje){
        Scanner captu = new Scanner(System.in);
        System.out.println(mensaje);
        int valor = captu.nextInt();
        return valor;
    }
    
    public static double capturarDouble(String mensaje){
        Scanner captu = new Scanner(System.in);
        System.out.println(mensaje);
        double valor = captu.nextDouble();
        return valor;
    }
    
    public static void circulo(){
        System.out.println("+++++CALCULAR ÁREA DEL CÍRCULO+++++");
        double radio = capturarDouble("Captura el radio del círculo: ");
        double area = Math.PI * Math.pow(radio, 2);
        System.out.println("El área del círculo es: " + area);
    }
    
    public static void rectangulo(){
        System.out.println("+++++CALCULAR ÁREA DEL RECTÁNGULO+++++");
        double base = capturarDouble("Captura la base del rectángulo: ");
        double altura = capturarDouble("Captura la altura del rectángulo: ");
        double area = base * altura;
        System.out.println("El área del Rectángulo es: " + area);
    }
    
    public static void triangulo(){
        System.out.println("+++++CALCULAR ÁREA DEL TRIÁNGULO+++++");
        double base = capturarDouble("Captura la base del triángulo: ");
        double altura = capturarDouble("Captura la altura del triángulo: ");
        double area = base * altura / 2;
        System.out.println("El área del Triángulo es: " + area);
    }
}
