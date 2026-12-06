public class Ej10Pag132 {
    public static void AsigarFicha(char[][] tabla,char jugador,int fila, int columna){
        if(tabla.length != 3 || tabla[0].length != 3){
            throw new IllegalArgumentException("La tabla debe ser de 3X3");
        }
        if(jugador != 'X' || jugador != 'O'){
            throw new IllegalArgumentException("Solo puedes colocar X o O");
        }
        
        
        for(int f = 0;f < tabla.length;f++){
            for(int c = 0;c<tabla[f].length;c++){
                if(f == fila && c == columna){
                    tabla[f][c] = jugador;
                }
            }
        }

        
    }

    public static char comprobarLinea(char[][] tabla){
        char comprobado = '0';
        if(tabla.length != 3 || tabla[0].length != 3){
            throw new IllegalArgumentException("La tabla debe ser de 3X3");
        }
        int punteroFila = 0;
        int punteroColum = 0;
        while(punteroFila < 3){
            int filaVerX = 0;
            int filaVerO = 0;
            if(tabla[punteroFila][punteroColum] == 'X'){
                filaVerX++;
            }
            else if(tabla[punteroFila][punteroColum] == 'O'){
                filaVerO++;
            }
            else{
               filaVerX = 0;
               filaVerO = 0;
            }
            punteroFila++;
        }

        while(punteroColum < 3){
            int filaHorX = 0;
            int filaHorO = 0;
            if(tabla[punteroFila][punteroColum] == 'X'){
                filaHorX++;
            }
            else if(tabla[punteroFila][punteroColum] == 'O'){
                filaHorO++;
            }
            else{
               filaHorX = 0;
               filaHorO = 0;
            }
            punteroColum++;
        }

        while(punteroFila < 3 && punteroColum < 3){
            int filaDigX = 0;
            int filaDigO = 0;
            if(tabla[punteroFila][punteroColum] == 'X'){
                filaDigX++;
            }
            else if(tabla[punteroFila][punteroColum] == 'O'){
                filaDigO++;
            }
            else{
               filaDigX = 0;
               filaDigO = 0;
            }
            punteroFila++;
            punteroColum++;

        }

        punteroFila = tabla.length - 1;
        punteroColum = tabla.length -1;

        while(punteroFila > 0 && punteroColum > 0){
            int filaDigX = 0;
            int filaDigO = 0;
            if(tabla[punteroFila][punteroColum] == 'X'){
                filaDigX++;
            }
            else if(tabla[punteroFila][punteroColum] == 'O'){
                filaDigO++;
            }
            else{
               filaDigX = 0;
               filaDigO = 0;
            }
            punteroFila--;
            punteroColum--;

        }
    }
    
    public static void main(String[] args){
        boolean ganador = false;
        char[][] tabla = {
                {'0','0','0'},
                {'0','0','0'},
                {'0','0','0'}
        };

        do{

        }while(ganador = false)

    }
}