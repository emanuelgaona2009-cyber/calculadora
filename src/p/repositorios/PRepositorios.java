/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package p.repositorios;

import java.util.Scanner;

/**
 *
 * @author Compu8
 */
public class PRepositorios {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner (System.in);
        
        System.out.println("Ingresa la letra correspondiente para cada operación: ");
        System.out.println("    s -> Suma");
        System.out.println("    r -> Resta");
        System.out.println("    c -> Cerrar");
        
        String letra = entrada.next();
        String operacion = letra.toLowerCase();
        char ul = operacion.charAt(0);
        
        System.out.println(ul);
    }
    
}
