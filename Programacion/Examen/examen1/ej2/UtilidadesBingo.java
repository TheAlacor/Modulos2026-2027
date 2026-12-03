public class UtilidadesBingo {
    public static boolean contieneNumero(int[] array, int objetivo) {
        boolean encontrado = false;
        for (int i = 0;i < array.length && !encontrado;i++) {
            if(array[i] == objetivo) {
                encontrado = true;
            }
        }
        return encontrado;
    }

    public static int[] generarArrayUnico(int cantidad, int min, int max){
        int rango = max - min + 1;
        if(cantidad > rango){
            throw new IllegalArgumentException("No hay suficientes numeros uncios en el rango");
        }

        int[] array = new int[cantidad];
        int i = 0;

        while (i < array.length) {
            int candidato = min + (int) (Math.random() * rango);
            if(!contieneNumero(array,candidato)) {
                array[i] = candidato;
                i++;
            }
        }

        return array;
    }

    public static int[][] generarMatrizSinRepetidosPorFila(int filas, int columnas, int min, int max) {
        int[][] matriz = new int[filas][columnas];
        for (int i = 0; i < filas; i++) {
            matriz[i] = generarArrayUnico(columnas, min, max);
        }
        return matriz;
    }

    public static void imprimirMatriz(int[][] matriz){
        for(int i = 0; i < matriz.length;i++) {
            for (int j = 0;j<matriz[i].length;j++){
                System.out.printf("%4d",matriz[i][j]);
            }
            System.out.println();
        }
        
    }

    public static int contarMayorOIguales(int[][] matriz, int limite) {
        int contador = 0;
        for (int i = 0; i<matriz.length; i++) {
            for(int j = 0;j<matriz[i].length;j++) {
                if(matriz[i][j] >= limite) {
                    contador++;
                }
            }
        }
        return contador;
    }


}