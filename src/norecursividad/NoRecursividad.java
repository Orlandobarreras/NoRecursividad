/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package norecursividad;

/**
 *
 * @author jobb2
 */
public class NoRecursividad {

    public static long fibonacci(int n) {
        if (n <= 1) return n;
        long a = 0, b = 1, c = 0;
        for (int i = 2; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return b;
    }


    public static int mcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static int count(Object datos[], int n, Object o) {
        int contador = 0;
        for (int i = 0; i < n; i++) {
            if (datos[i].equals(o)) {
                contador++;
            }
        }
        return contador;
    }

    public static void reverse(Object datos[], int inicio, int fin) {
        while (inicio < fin) {
            Object temp = datos[inicio];
            datos[inicio] = datos[fin];
            datos[fin] = temp;
            inicio++;
            fin--;
        }
    }

  
    public static void main(String[] args) {

        System.out.println("Fibonacci de 5: " + fibonacci(5));
        System.out.println("Fibonacci de 40: " + fibonacci(40));

        System.out.println("MCD de 45 y 75: " + mcd(45, 75));
        System.out.println("MCD de 47 y 91: " + mcd(47, 91));

        Integer[] arreglo1 = {1, 2, 3, 3, 2, 3, 1};
        System.out.println("Ocurrencias de 3: " + count(arreglo1, arreglo1.length, 3));
        System.out.println("Ocurrencias de 1: " + count(arreglo1, arreglo1.length, 1));

        Character[] arreglo2 = {'A', 'B', 'C', 'B', 'A', 'B', 'D'};
        System.out.println("Ocurrencias de 'C': " + count(arreglo2, arreglo2.length, 'C'));
        System.out.println("Ocurrencias de 'E': " + count(arreglo2, arreglo2.length, 'E'));

        Integer[] arreglo3 = {1, 2, 3, 4, 5};
        reverse(arreglo3, 0, arreglo3.length - 1);
        System.out.print("Arreglo invertido [1,2,3,4,5]: ");
        for (Object n : arreglo3) System.out.print(n + " ");
        System.out.println();

        Character[] arreglo4 = {'A', 'B', 'C', 'D'};
        reverse(arreglo4, 0, arreglo4.length - 1);
        System.out.print("Arreglo invertido ['A','B','C','D']: ");
        for (Object n : arreglo4) System.out.print(n + " ");
        System.out.println();
    }
    
}
