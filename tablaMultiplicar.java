package com.mycompany.ejerciciosjava;
import java.util.Scanner;

public class tablaMultiplicar {
    public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    
    int numEntero, multiplicacion, numPares = 0;
    
        System.out.println("Ingrese un numero entero");
        numEntero =teclado.nextInt();
        
        for (int i= 1; i <= 10 ; i++) {
            multiplicacion = numEntero * i;
            System.out.println("el resultado de multiplicacion es: " + multiplicacion); 
            
            if (multiplicacion % 2 == 0) {
                numPares = numPares + 1;
            } 
               
        }
    
        System.out.println("La cantidad de numeros pares es: "+ numPares);
    
    teclado.close();
    }
   
    
    
}
