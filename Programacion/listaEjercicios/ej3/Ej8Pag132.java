public class Ej8Pag132{
    public static int asignarNumero(char columna) {
        switch (columna) {
            case 'a':
                return 0;
            case 'b':
                return 1;
            case 'c':
                return 2;
            case 'd':
                return 3;
            case 'e':
                return 4;
            case 'f':
                return 5;
            case 'g':
                return 6;
            case 'h':
                return 7;
            default:
                return -1;
        }
    }

    public static char asignarLetra(int columna) {
        switch (columna) {
            case 0:
                return 'a';
            case 1:
                return 'b';
            case 2:
                return 'c';
            case 3:
                return 'd';
            case 4:
                return 'e';
            case 5:
                return 'f';
            case 6:
                return 'g';
            case 7:
                return 'h';
            default:
                return ' ';
        }
    }

    public static int filaMostrar(int fila) {
        switch (fila) {
            case 0:
                return 8;
            case 1:
                return 7;
            case 2:
                return 6;
            case 3:
                return 5;
            case 4:
                return 4;
            case 5:
                return 3;
            case 6:
                return 2;
            case 7:
                return 1;
            default:
                return -1;
        }
    }

    public static void mostrarPosiciones(int[][] tablero, String posicion) {
        if (tablero == null || tablero.length != 8 || tablero[0].length != 8) {
            throw new IllegalArgumentException("El tablero debe ser de 8x8");
        }

        if(posicion == null || posicion.length() != 2){
            throw new IllegalArgumentException("La posicion no es valida");
        }

        char columnaChar = posicion.charAt(0);
        int filaAjedrez = posicion.charAt(1) - '0';

        int colInicial = asignarNumero(columnaChar);
        if(colInicial == -1 || filaAjedrez < 1 || filaAjedrez > 8){
            throw new IllegalArgumentException("Coordenada fuera del tablero");
        }

        int filaInicial = 8 - filaAjedrez;
        tablero[filaInicial][colInicial] = 1;

        //Arriba-izquierda
        int punteroFila = filaInicial -1;
        int punteroColumna = colInicial - 1;
        while (punteroFila >= 0 && punteroColumna >= 0){
            tablero[punteroFila][punteroColumna] = 2;
            punteroFila--;
            punteroColumna--;
        }

        //Arriba-derecha
        punteroFila = filaInicial - 1;
        punteroColumna = colInicial + 1;
        while (punteroFila >= 0 && punteroColumna < 8){
            tablero[punteroFila][punteroColumna]  = 2;
            punteroFila--;
            punteroColumna++;
        }

        //abajo-izquierda
        punteroFila = filaInicial + 1;
        punteroColumna = colInicial - 1;
        while (punteroFila < 8 && punteroColumna >= 0){
            tablero[punteroFila][punteroColumna] = 2;
            punteroFila++;
            punteroColumna--;
        }

        //abajo-derecha
        punteroFila = filaInicial + 1;
        punteroColumna = colInicial + 1;
        while (punteroFila < 8 && punteroColumna < 8){
            tablero[punteroFila][punteroColumna] = 2;
            punteroFila++;
            punteroColumna++;
        }

        System.out.println("El alfil puede moverse a las siguientes posiciones: ");
        for(int f = 7;f>=0;f--){
            for (int c = 0;c<8;c++) {
                if(tablero[f][c] == 2){
                    System.out.print(" " + asignarLetra(c) + filaMostrar(f) + " ");
                }
            }
        }
        System.out.println();
    }

    public static void mostrarTablero(int[][] tablero){
        for(int i = 0;i<tablero.length;i++){
            for(int j = 0;j<tablero[i].length;j++){
                System.out.print(tablero[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args){
        int[][] tablero = new int[8][8];
        String posicion = "d5";

        mostrarPosiciones(tablero, posicion);
        System.out.println();
        mostrarTablero(tablero);
    }
    
}    
    
    