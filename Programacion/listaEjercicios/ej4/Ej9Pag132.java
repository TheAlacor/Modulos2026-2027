public class Ej9Pag132 {
    public static int[][] mostrarCambio(int[][] matriz){
        if(matriz == null || matriz.length != 12){
            throw new IllegalArgumentException("La matriz debe ser de 12X12");
        }
        int[][] nuevaMatriz = new int[12][12];

        int filas =matriz.length;
        int cols = matriz[0].length;

        for(int f = 0;f<matriz.length;f++){
            for(int c = 0;c<matriz[f].length;c++){
                int nuevaF = f;
                int nuevaC = c;
                if(c < cols - 1){
                    nuevaF = f;
                    nuevaC = c + 1;
                    
                }
                else if(c == cols - 1 && f < filas - 1){
                    nuevaF = f + 1;
                    nuevaC = 0;
                    
                }
                else{
                    nuevaF = 0;
                    nuevaC = 0;
                }
                nuevaMatriz[nuevaF][nuevaC] =  matriz[f][c];

            }
        }
        return nuevaMatriz;

    }

    public static void mostrarMatriz(int[][] matriz){
        for(int i = 0;i<matriz.length;i++){
            for(int j = 0;j<matriz[i].length;j++){
                System.out.printf("%4d",matriz[i][j]);
            }
            System.out.println();
        }
    }

    public static void generarNum(int[][] matriz){
        for(int i = 0;i<matriz.length;i++){
            for(int j = 0;j<matriz[i].length;j++){
                matriz[i][j] = (int) (Math.random() * 101);
            }
        }
    }
    public static void main(String[] args){
        int[][] matriz = new int[12][12]; 
        generarNum(matriz);
        mostrarMatriz(matriz);
        System.out.println();
        mostrarMatriz(mostrarCambio(matriz));
        
    }
}