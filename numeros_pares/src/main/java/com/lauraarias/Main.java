package com.lauraarias;

public class Main {
    public static void main(String[] args) {
        int [][] matriz ={
            {2,6,8},
            {9,2,4},
            {3,12,14},
            };
         
        for (int filas = 0; filas < matriz.length; filas++){
            for(int columnas = 0; columnas <matriz[filas].length; columnas++){
                int numero = matriz[filas][columnas];  //Guarda en la variable numero el valor actual de la matriz.
                if(numero % 2 == 0){
                    System.out.println(" El número " + numero + " es par "  );
                    } else {
                        System.out.println(" El número " + numero + " es impar " );
                       
                }
            }
            
        }
    }
}
    