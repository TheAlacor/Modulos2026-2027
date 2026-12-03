public class JuegoBingo {

    public static void main(String[] args) {
        int filas = 3;
        int columnas = 5;
        int minNumero = 1;
        int maxNumero = 50;

        int[][] carton = CartonBingo.crearCarton(filas, columnas, minNumero, maxNumero);
        int[] bombo = UtilidadesBingo.generarArrayUnico(maxNumero - minNumero + 1, minNumero, maxNumero);

        System.out.println("=== CARTON INICIAL ===");
        UtilidadesBingo.imprimirMatriz(carton);
        System.out.println();

        boolean lineaCantada = false;
        boolean bingoCantado = false;

        for (int i = 0; i < bombo.length && !bingoCantado; i++) {
            int bola = bombo[i];
            boolean acertado = CartonBingo.marcarNumero(carton, bola);

            System.out.printf("Bola #%d: %d", i + 1, bola);
            if (acertado) {
                System.out.println(" -> ¡Marcado en el carton!");
                UtilidadesBingo.imprimirMatriz(carton);
                System.out.println("Aciertos acumulados: " + CartonBingo.contarAciertos(carton));
            } else {
                System.out.println(" -> No esta en el carton.");
            }

            if (!lineaCantada && CartonBingo.hayLinea(carton)) {
                lineaCantada = true;
                System.out.println("*** ¡LINEA! Una fila completa ha sido tachada. ***");
            }

            if (CartonBingo.cartonCompleto(carton)) {
                bingoCantado = true;
                System.out.println("*** ¡BINGO! Todos los numeros del carton han salido. ***");
            }

            System.out.println("----------------------------------------");
        }
    }
}