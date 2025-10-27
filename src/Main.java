import EjerciciosHechizoWhile.WhileEj1;
import EjerciciosHechizoWhile.WhileEj2;
import EjerciciosHechizoWhile.WhileEj3;
import EjerciciosHechizoWhile.WhileEj4;
import EjerciciosHechizoWhile.WhileEj5;

import EjerciciosHechizoFor.ForEj1;
import EjerciciosHechizoFor.ForEj2;
import EjerciciosHechizoFor.ForEj3;
import EjerciciosHechizoFor.ForEj4;
import EjerciciosHechizoFor.ForEj5;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== WHILE HECHIZO (5 ejercicios) =====");

        // WhileEj1:
        // Imprime una secuencia del 1 al 10.
        // Empieza en 1 y va sumando 1 en cada paso:
        // 1, 2, 3, 4, ..., 10.
        new WhileEj1().ejecutar();

        // WhileEj2:
        // Imprime solo números pares desde 2 hasta 22.
        // Empieza en 2 y va sumando 2 en cada paso:
        // 2, 4, 6, 8, ..., 22.
        new WhileEj2().ejecutar();

        // WhileEj3:
        // Imprime solo números impares desde 1 hasta 19.
        // Empieza en 1 y va sumando 2 en cada paso:
        // 1, 3, 5, 7, ..., 19.
        new WhileEj3().ejecutar();

        // WhileEj4:
        // Imprime múltiplos de 3 desde 0 hasta 30.
        // Empieza en 0 y va sumando 3 en cada paso:
        // 0, 3, 6, 9, ..., 30.
        new WhileEj4().ejecutar();

        // WhileEj5:
        // Imprime múltiplos de 7 desde 7 hasta 70.
        // Empieza en 7 y va sumando 7 en cada paso:
        // 7, 14, 21, 28, ..., 70.
        // (equivale a la tabla del 7)
        new WhileEj5().ejecutar();



        System.out.println();


        System.out.println("===== FOR HECHIZO (5 ejercicios) =====");

        // ForEj1:
        // Imprime una secuencia del 1 al 10.
        // Empieza en 1 y va sumando 1 en cada paso:
        // 1, 2, 3, 4, ..., 10.
        new ForEj1().ejecutar();

        // ForEj2:
        // Imprime solo números pares desde 2 hasta 20.
        // Empieza en 2 y va sumando 2 en cada paso:
        // 2, 4, 6, 8, ..., 20.
        new ForEj2().ejecutar();

        // ForEj3:
        // Imprime solo números impares desde 1 hasta 19.
        // Empieza en 1 y va sumando 2 en cada paso:
        // 1, 3, 5, 7, ..., 19.
        new ForEj3().ejecutar();

         // ForEj4:
         // Imprime múltiplos de 5 desde 5 hasta 50.
         // Empieza en 5 y va sumando 5 en cada paso:
         // 5, 10, 15, 20, ..., 50.
        // (tabla del 5)
        new ForEj4().ejecutar();

         // ForEj5:
         // Imprime múltiplos de 10 desde 10 hasta 100.
         // Empieza en 10 y va sumando 10 en cada paso:
         // 10, 20, 30, 40, ..., 100.
        // (tabla del 10)
        new ForEj5().ejecutar();
    }
}