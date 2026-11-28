package com.mycompany.ejerciciosjava;

import java.util.Scanner;

public class acumulacionPromedio {
    public static void main(String[] args) {
       Scanner teclado = new Scanner(System.in);
       
       int num, suma = 0, contador = 0;
       double promedio;
       
        System.out.println("ingrese un numero");
        num =teclado.nextInt();
        
        while (num >= 0 ) {            
            suma = suma + num;
            
            contador = contador + 1;
            
            System.out.println("Ingrese otro numero");
            num =teclado.nextInt();
        }
       
        if (contador > 0) {
            promedio = suma / contador;
            System.out.println("La suma total: " + suma);
            System.out.println("La cantidad de numeros ingresados fue: " + contador);
            System.out.println("El resultado del promedio es: " + promedio);
        } else {
            System.out.println("ERROR. El numero ingresado no es valido");
        }
      
        teclado.close();
        
    }
    
}
