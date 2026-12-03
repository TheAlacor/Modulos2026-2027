public class MinimoMaximo{
    public static void main(String[] args) {
        
        int filas = 10;
        int columnas = 10;
        
        int[][] matrizAzar = new int[filas][columnas];

        for(int i = 0; i<matrizAzar.length;i++){
            for(int j = 0; j<matrizAzar[i].length;j++){
                matrizAzar[i][j] = (int) (Math.random() * (300 - 200 + 1) + 200);
            }
        }

        MostrarMatriz(matrizAzar);

        //Minimo(matrizAzar);
        //Maximo(matrizAzar);

        System.out.println("");

        Diagonal(matrizAzar);
        DiagonalAlReves(matrizAzar);
    }

    public static void MostrarMatriz(int[][] matriz){
        for(int i = 0;i<matriz.length;i++){
            System.out.print("\n");
            for(int j = 0;j<matriz[i].length;j++){
                if(matriz[i][j] < 100 && matriz[i][j] > 9){
                    System.out.print(matriz[i][j] + "  ");
                }
                else if(matriz[i][j] < 10){
                    System.out.print(matriz[i][j] + "   ");
                }
                else
                    System.out.print(matriz[i][j] + " ");
            }
        }
    }

    public static void Minimo(int[][] matriz){
        int filaMin = 0;
        int colMin = 0;
        int Min = matriz[0][0];
        for(filaMin = 0; filaMin<matriz.length;filaMin++){
            for(colMin = 0; colMin<matriz[filaMin].length;colMin++){
                if(matriz[filaMin][colMin] < Min){
                    Min = matriz[filaMin][colMin];
                }
            }
        }
        System.out.println("\nEl minimo de la matriz es: " + Min + " en la fila " + filaMin + ",columna " + colMin);
    }

    public static void Maximo(int[][] matriz){
        int filaMax = 0;
        int colMax = 0;
        int Max = matriz[0][0];
        for(filaMax = 0; filaMax<matriz.length;filaMax++){
            for(colMax = 0; colMax<matriz[filaMax].length;colMax++){
                if(matriz[filaMax][colMax] > Max){
                    Max = matriz[filaMax][colMax];
                }
            }
        }
        System.out.println("\nEl maximo de la matriz es: " + Max + " en la fila " + filaMax + ",columna " + colMax);
    }

    public static void Diagonal(int[][] matriz){


        int n = matriz.length;
        int max = matriz[0][0];
        int min = matriz[0][0];
        int suma = 0;

        for (int i = 0; i < n; i++) {
            int valor = matriz[i][i];

            System.out.print(valor);
            if (i < n - 1) {
                System.out.print(" - ");
            }

            if (valor > max) {
                max = valor;
            }
            if (valor < min) {
                min = valor;
            }
            suma += valor;
        }

        double media = (double) suma / n;

        System.out.println("\n");
        System.out.println("Máximo de la diagonal: " + max);
        System.out.println("Mínimo de la diagonal: " + min);
        System.out.printf("Media de la diagonal: %.2f%n", media);
    
    }

    public static void DiagonalAlReves(int[][] matriz){


        int n = matriz.length;
        int max = matriz[n - 1][0];
        int min = matriz[n - 1][0];
        int suma = 0;

        int fila = n - 1; // empieza en la última fila (9)
        int col = 0;      // empieza en la primera columna (0)

        while (fila >= 0 && col < n) {
            int valor = matriz[fila][col];

            System.out.print(valor);
            if (fila > 0) { // mientras no estemos en la primera fila (fila == 0)
                System.out.print(" - ");
            }

            if (valor > max) {
                max = valor;
            }
            if (valor < min) {
                min = valor;
            }
            suma += valor;

            fila--; // sube una fila (9 -> 8 -> ... -> 0)
            col++;  // avanza una columna (0 -> 1 -> ... -> 9)
        }

        double media = (double) suma / n;

        System.out.println("\n");
        System.out.println("Máximo de la diagonal: " + max);
        System.out.println("Mínimo de la diagonal: " + min);
        System.out.printf("Media de la diagonal: %.2f%n", media);
    
    }
}