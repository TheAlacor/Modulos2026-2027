public class CartonBingo {

    public static final int MARCADO = 0;

    public static int[][] crearCarton(int filas, int columnas, int min, int max) {
        return UtilidadesBingo.generarMatrizSinRepetidosPorFila(filas, columnas,min,max);
    }
    public static boolean marcarNumero(int[][] carton, int numero) {
        boolean marcado = false;

        for (int i = 0;i<carton.length && !marcado;i++){
            for(int j= 0;j<carton[i].length && !marcado;j++) {
                if(carton[i][j] == numero) {
                    carton[i][j] = MARCADO;
                    marcado = true;
                }
            }
        }
        return marcado;
    }

    public static boolean filaCompleta(int[][] carton, int fila) {
        boolean completo = true;
        if(fila < 0 || fila >= carton.length) {
            completo = false;
        }

        for(int j = 0;j < carton[fila].length && completo;j++) {
            if(carton[fila][j] != MARCADO){
                completo = false;
            }
        }
        return completo;
    }

    public static boolean hayLinea(int[][] carton) {
        boolean linea = false;
        for(int i = 0; i < carton.length && !linea; i++) {
            if(filaCompleta(carton, i)) {
                linea = true;
            }
        }
        return linea;
    }

    public static boolean cartonCompleto(int[][] carton) {
        boolean bingo = true;
        for (int i = 0; i < carton.length && bingo;i++) {
            for(int j = 0; j<carton[i].length && bingo; j++) {
                if(carton[i][j] != MARCADO) {
                    bingo = false;
                }
            }
        }
        return bingo;
    }

    public static int contarAciertos(int[][] carton) {
        int aciertos = 0;
        for (int i = 0; i < carton.length; i++) {
            for (int j = 0; j < carton[i].length; j++) {
                if (carton[i][j] == MARCADO) {
                    aciertos++;
                }
            }
        }
        return aciertos;
    }
}

