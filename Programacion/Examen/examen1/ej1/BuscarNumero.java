import java.util.Arrays;
import java.util.Scanner;

public class BuscarNumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //int[] array = generador(9,20,0);

        //System.out.println("Array generado: " + Arrays.toString(array));
        //System.out.println("Introduce un numero para comprobar si esta en el array:");

        //int number = sc.nextInt();

        //System.out.println(contieneNumero(array, number));

        int[][] matriz = generadorMatriz(3, 5, 20, 5);

        mostrarMatriz(matriz);

        
        System.out.println("Mayores/Iguales: " + Arrays.toString(cuantosMayorOIgual(matriz, 10)));

        //sc.close();
    }

    public static int[] generadorArray(int cantidad, int max, int min) {
    int rango = max - min + 1;
    if (cantidad > rango){
        throw new IllegalArgumentException("No hay suficientes números únicos en el rango");
    }

    int[] array = new int[cantidad];
    int i = 0;

    while(i<array.length) {
        int candidato = min + (int) (Math.random() * rango);
        if (!contieneNumero(array, candidato)) {
            array[i] = candidato;
            i++;
        }
    }

    return array;
}

    public static boolean contieneNumero(int[] array, int num) {
        boolean esta = false;

        for (int i = 0; i < array.length && !esta; i++) {
            if (array[i] == num) {
                esta = true;
            }
        }
        return esta;
    }

    public static int[][] generadorMatriz(int filas, int columnas,int max,int min) {
        int[][] matriz = new int[filas][columnas];
        

        for(int i= 0;i < matriz.length;i++){
            matriz[i] = generadorArray(columnas, max, min);
        }
        return matriz;
    }

    public static void mostrarMatriz(int[][] matriz){
        for(int i= 0;i < matriz.length;i++){
            System.out.print("\n");
            for(int j = 0;j<matriz[i].length;j++){
                System.out.printf("%-3d",matriz[i][j]);
            }
        }
    }

    public static int[] cuantosMayorOIgual(int[][] matriz,int limite) {
        int mayor = 0;
        int igual = 0;
        for(int i= 0;i < matriz.length;i++){
            for(int j = 0;j<matriz[i].length;j++){
                if(matriz[i][j] > limite){
                    mayor++;
                }
                else if(matriz[i][j] == limite){
                    igual++;
                }
            }
        }
        int[] arrayContadores = new int[2];
        arrayContadores[0] = mayor;
        arrayContadores[1] = igual;

        return arrayContadores;
    }

    public static boolean marcarNumero(int[][] carton, int numero) {
        boolean marcado = false;

        for (int i = 0; i < carton.length && !marcado; i++) {
            for (int j = 0; j < carton[i].length && !marcado; j++) {
                if (carton[i][j] == numero) {
                    carton[i][j] = 0; // Marcamos el número
                    marcado = true;   // Activamos la bandera para cortar ambos bucles
                }
            }
        }

        return marcado;
    }

    public static boolean filaCompleta(int[][] carton, int fila) {
        boolean filaCompleta = true; 
        for(int j = 0;j<carton[fila].length && !filaCompleta;j++){
            if(carton[fila][j] == -1){
                filaCompleta = false;
            }
        }
        return filaCompleta;
    }
}