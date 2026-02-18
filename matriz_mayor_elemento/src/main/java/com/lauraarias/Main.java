package com.lauraarias;
//El for recorre todos los números de la matriz
//El if decide si el número actual es mayor
public class Main {
    public static void main(String[] args) {
        int[][] matriz = { // Declarla 
                { 3, 9, 6 },
                { 7, 3, 2 },
                { 9, 3, 2 }
        };

        int mayor = matriz[0][0]; 
        for (int filas = 0; filas < matriz.length; filas++) {  //cantidad total de filas
            for (int columnas = 0; columnas < matriz[filas].length; columnas++) { //La cantidad de columnas de esa fila
                if (matriz[filas][columnas] > mayor) {  
                mayor = matriz[filas][columnas]; //Como encontré un número más grande, ahora ese será el nuevo mayor.”
            }
           
        }
        
    }
     System.out.println("El número mayor es: " + mayor);
}
}
