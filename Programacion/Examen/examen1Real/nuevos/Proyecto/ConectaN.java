import java.util.Scanner;

public class ConectaN{

    public static final int CASILLA_VACIA = 0;
    public static final int FICHA_CIRCULO = 1;
    public static final int FICHA_EQUIS = 2;

    public static void main(String[] args){

        int[][] tablero = crearTablero(9,10);

        mostrarTablero(tablero);
        
        
    }

    public static int[][] crearTablero(int filas,int cols){
        int[][] tablero = new int[filas][cols];

        if(filas < 6 && cols < 7){
            throw new IllegalArgumentException("El tablero no puede ser menor a 6 filas y 7 columnas");
        }

        for(int i = 0;i < filas;i++){
            for(int j = 0; j < cols;j++){
                tablero[i][j] = CASILLA_VACIA;
            }
        }
        return tablero;
    }

    public static void mostrarTablero(int[][] tablero){
        System.out.println("---- Tablero de juego ----");
        System.out.println();
        for(int i = 0;i<tablero.length;i++){
            for(int j = 0;j<tablero[i].length;j++){
                System.out.print(" " + tablero[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void mostrarTablero(int[][] tablero, int columna){
        System.out.println("---- Tablero de juego ----");
        System.out.println();
        for(int i = 0;i<tablero.length;i++){
            for(int j = 0;j<tablero[i].length;j++){
                System.out.print(" " + tablero[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println("Columna donde se ha colocado la ficha: " + columna);
    }

    public static void empezarJuegoPvP(int[][] tablero,int capturas){
        Scanner sc = new Scanner(System.in);
        if(capturas < 4){
            throw new IllegalArgumentException("Las capturas deben tener un minimo de 4");
        }
        else if(capturas > tablero.length){
            throw new IllegalArgumentException("Las capturas no pueden ser mayor que el espacio total del tablero");
        }

        System.out.println("La partida ha comenzado,elegid quien empieza primero,insertar vuestrosa nombres:");
        System.out.println("  --- 1º Jugador: ");
        String jugador1 = sc.nextLine();
         System.out.println("  --- 2º Jugador: ");
        String jugador2 = sc.nextLine();
        
    }

    public static boolean colocarFicha(int[][] tablero, int ficha, int columna) {
        if (tablero == null || tablero.length == 0 || tablero[0].length == 0) {
            return false;
        }
        if (columna < 0 || columna >= tablero[0].length) {
            return false;
        }
        if (ficha != FICHA_CIRCULO && ficha != FICHA_EQUIS) {
            return false;
        }

        int fila = tablero.length - 1;

        // Subimos desde la fila inferior mientras la casilla esté ocupada
        while (fila >= 0 && tablero[fila][columna] != CASILLA_VACIA) {
            fila--;
        }

        // Si fila < 0, la columna está llena
        if (fila < 0) {
            return false;
        }

        tablero[fila][columna] = ficha;
        return true;
    }

    public static boolean comprobarLinea(int[][] tablero, int columna, int n) {
        if (tablero == null || tablero.length == 0 || tablero[0].length == 0) {
            return false;
        }
        if (columna < 0 || columna >= tablero[0].length || n <= 0) {
            return false;
        }

        // 1. Buscar la última ficha colocada en 'columna' (de arriba a abajo)
        int fila = -1;
        for (int i = 0; i < tablero.length && fila == -1; i++) {
            if (tablero[i][columna] != CASILLA_VACIA) {
                fila = i;
            }
        }

        // Si la columna está vacía, no hay ficha desde la que comprobar
        if (fila == -1) {
            return false;
        }

        int ficha = tablero[fila][columna];

        // 2. Comprobar los 4 ejes (cada eje = sentido positivo + sentido negativo - 1 ficha central)
        // Vertical: (1, 0) y (-1, 0)
        int vertical = 1 + contarSentido(tablero, fila, columna, 1, 0, ficha)
                        + contarSentido(tablero, fila, columna, -1, 0, ficha);
        if (vertical >= n) {
            return true;
        }

        // Horizontal: (0, 1) y (0, -1)
        int horizontal = 1 + contarSentido(tablero, fila, columna, 0, 1, ficha)
                            + contarSentido(tablero, fila, columna, 0, -1, ficha);
        if (horizontal >= n) {
            return true;
        }

        // Diagonal principal (\): (1, 1) y (-1, -1)
        int diagPrincipal = 1 + contarSentido(tablero, fila, columna, 1, 1, ficha)
                            + contarSentido(tablero, fila, columna, -1, -1, ficha);
        if (diagPrincipal >= n) {
            return true;
        }

        // Diagonal secundaria (/): (1, -1) y (-1, 1)
        int diagSecundaria = 1 + contarSentido(tablero, fila, columna, 1, -1, ficha)
                            + contarSentido(tablero, fila, columna, -1, 1, ficha);
        if (diagSecundaria >= n) {
            return true;
        }

        return false;
    }

    private static int contarSentido(int[][] tablero, int fila, int col, int df, int dc, int ficha) {
        int contador = 0;
        int f = fila + df;
        int c = col + dc;

        while (f >= 0 && f < tablero.length && c >= 0 && c < tablero[0].length && tablero[f][c] == ficha) {
            contador++;
            f += df;
            c += dc;
        }

        return contador;
    }
}