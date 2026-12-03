import java.util.Scanner;

public class TablaSuma {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int filas = 4;
        int columnas = 5;
        int[][] matriz = new int[filas][columnas];

        System.out.println("Introduce 20 números enteros");
        for (int i = 0; i<filas;i++) {
            for (int j = 0; j<columnas;j++) {
                System.out.printf("Fila %d, Columna %d: ",i + 1, j + 1);
                matriz[i][j] = sc.nextInt();

            }
        }

        System.out.println("\n--- RESULADO TIPO HOJA DE CÁLCULO ---\n");

        int[] sumaColumnas = new int[columnas];
        int sumaTotal = 0;

        for (int i = 0; i< filas; i++) {
            int sumaFila = 0;
            for(int j = 0;j<columnas;j++) {
                System.out.printf("%7d ", matriz[i][j]);
                sumaFila += matriz[i][j];
                sumaColumnas[j] += matriz[i][j];

            }

            System.out.printf("| %7d\n", sumaFila);
            sumaTotal += sumaFila;
        }

        
        for (int j = 0; j < columnas; j++) {
            System.out.print("--------");
        }
        System.out.println("+--------");

       
        for (int j = 0; j < columnas; j++) {
            System.out.printf("%7d ", sumaColumnas[j]);
        }
        System.out.printf("| %7d\n", sumaTotal);

        sc.close();
     }
}