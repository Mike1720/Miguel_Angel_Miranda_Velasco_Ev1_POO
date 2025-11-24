import java.util.Scanner;

public class MANK {
    static void main(String[] args) {
        //DECLARACIÓN DE VARIABLES
        Scanner sc = new Scanner(System.in); // Lector de teclado
        int numberOfIterations = 10; // Número de iteraciones
        int[] nums = new int[numberOfIterations]; // Arreglo de 10 valores enteros (Reales)
        int currentValue = 0; // Valor actual ingresado (Inicializado en 0)
        String mask = ""; // Resultado de la mascara


        System.out.println("----- Teclea la secuencia de números -----");
        // Bucle for
        for (int i = 0; i < nums.length; i++) {
            System.out.printf("%d: ", i + 1); // Impresión por consola del valor de la iteración + 1
            currentValue = sc.nextInt(); // Se asigna el valor actual leido por el Scanner
            nums[i] = evaluateNumber(currentValue);
        }
        mask = getMask(nums);
        System.out.println("La mascará que le corresponde es: " + mask);
    }

    /*
    * Método evaluateNumber
    *    Se recibe como parametro un numero y se evalua en la condición number >=0, si es verdadero se devuelve 0, sino 1.
    **/
    static int evaluateNumber(int number) {
        return number >= 0 ? 0 : 1; // Evaluar con operador ternario la condición y retornar el valor designado a cada una de estas.
    }

    /*
    * Método getmask
    *    Se recibe como parametro una arreglo de enteros, añadiendo cada elemento contenido por el a una cadena de caracteres
    *  */
    static String getMask(int[] numbers) {
        // Inicialización de cadena vacia de caracteres
        String mask = "";

        // Recorrido de elementos del arreglo recibido como parametro
        for (int i = 0; i < numbers.length; i++) {
            mask += numbers[i]; // Se asigna el valor actual contenido en el arreglo a la cadena de caracteres
        }
        // Se retorna la mascara generada
        return mask;
    }
}
