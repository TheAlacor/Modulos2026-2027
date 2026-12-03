public class RotarIzquierda {
    public static boolean rotarIzquierda(int[] array,int n){
        boolean nulo = false;
        if(array == null || array.length <= 1 || n <= 0){
            nulo = true;
        }

        int pasos = n % array.length;

        for(int p = 0; p < pasos; p++){
            int primero = array[0];
            for(int j = 0;j < array.length - 1; j++) {
                array[j] = array[j + 1];
            }
            array[array.length - 1] = primero;
        }
        return nulo;
    }

    public static boolean rotarIzquierdaMatriz(int[][] matriz, int n){
        boolean nulo = false;
        if(matriz == null || matriz.length <= 1 || matriz[0].length == 0 || n <= 0){
            nulo = true;
        }

        int filas = matriz.length;
        int cols = matriz[0].length;

        for(int paso = 0;paso < n;paso++){
            int bajando = matriz[0][0];

            for(int i = 1; i< filas; i++){
                int siguienteQueBaja = matriz[i][0];

                for(int j = 0; j<cols - 1;j++) {
                    matriz[i][j] = matriz[i][j + 1];
                }
                matriz[i][cols - 1] = bajando;

                bajando = siguienteQueBaja;
            }
        }
        return nulo;
    }

    public static void imprimirArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + (i < arr.length - 1 ? ", " : ""));
        }
        System.out.println();
    }

    public static void imprimirMatriz(int[][] mat) {
        for (int i = 0; i < mat.length; i++) {
            imprimirArray(mat[i]);
        }
    }

    public static void main(String[] args) {
        int[] filaPrueba = {1, 2, 3, 4, 5};
        rotarIzquierda(filaPrueba, 2);
        System.out.print("Array rotado 2 a la izquierda: ");
        imprimirArray(filaPrueba); // 3, 4, 5, 1, 2

        int[][] matriz = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };
        rotarIzquierdaMatriz(matriz, 1);
        System.out.println("Matriz tras 1 rotacion con arrastre:");
        imprimirMatriz(matriz);
    }

}