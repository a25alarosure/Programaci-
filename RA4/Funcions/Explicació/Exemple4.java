package Funcions;
public class Exemple4 {
    public static int suma(int a, int b) {
        return a + b;
    }
        public static double suma(double a, double b) {
        return a + b;
    }
    public static void main(String[] args) {
        System.out.println(suma(5, 7)); // crida int
        System.out.println(suma(5.5, 7.3)); // crida double
    }
}