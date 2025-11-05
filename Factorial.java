
public class Factorial {

   
    /** Calcula el factorial de un número entero positivo.
     * @param n // numero entero positivo pasado como argumento.
     * @return long
     */
    public static long calcularFactorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("El número debe ser positivo.");
        }

        long resultado = 1;
        for (int i = 1; i <= n; i++) {
            resultado *= i;
        }

        return resultado;
    }

    
    /** 
     * @param args
     */
    public static void main(String[] args) {
        int numero = 5;
        System.out.println("El factorial de " + numero + " es: " + calcularFactorial(numero));
    }
}
