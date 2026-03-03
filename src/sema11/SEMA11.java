/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sema11;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class SEMA11 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int filas = 5;
        int columnas=5;
        int[][] matriz = new int [filas][columnas];  
        
        System.out.println("ingresa de los valores de la matriz");
        for(int i = 0; i < filas; i ++){
            for(int j=0;j< columnas;j ++){
                System.out.print("elementos["+ i +"]["+ j +"];"
                );
                     matriz[i] [j]= sc.nextInt();   
            }
        }
             System.out.println("\nmatriz en forma de tabla");
             
             for(int i=0; i< filas; i ++){
                 for(int j=0; j< columnas; j++){
                     System.out.print(matriz[i] [j]+"\t");
                 }
                 System.out.println();
             }
        
        
        
        
    }
    
}
