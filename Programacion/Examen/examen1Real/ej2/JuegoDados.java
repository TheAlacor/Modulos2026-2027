public class JuegoDados {
    public static int[] lanzarDados(int cantidad){
        int[] dados = new int[cantidad];

        for(int i = 0;i<dados.length;i++){
            dados[i] = 1 + (int) (Math.random() * 6);
        }
        return dados;
    }

    public static int[] contarFrecuencias(int[] dados){
        int[] frecuencias = new int[7];
        for (int i = 0; i < dados.length;i++){
            int cara = dados[i];
            if(cara >= 1 && cara <= 6){
                frecuencias[cara]++;
            }
        }
        return frecuencias;
    }

    public static int evaluarTirada(int[] dados){
        if(dados == null || dados.length != 5){
            return -1;
        }

        for (int i = 0; i < dados.length; i++) {
            if(dados[i] < 1 || dados[i] > 6){
                return -1;
            }
        }

        int[] freq = contarFrecuencias(dados);

        int parejas = 0;
        boolean tieneTrio = false;
        boolean tienePoker = false;
        boolean tieneCincoIguales = false;

        for(int cara = 1;cara <= 6;cara++){
            if(freq[cara] == 5){
                tieneCincoIguales = true;
            }
            else if(freq[cara] == 4){
                tienePoker = true;
            }
            else if(freq[cara] == 3){
                tieneTrio = true;
            }
            else if(freq[cara] == 2){
                parejas++;
            }

        }

        int resultado = 0;

        if(tieneCincoIguales){
            resultado = 6;
        }
        if(tienePoker){
            resultado = 5;
        }
        if(tieneTrio && parejas == 1){
            resultado = 4;
        }
        if(tieneTrio){
            resultado = 3;
        }
        if(parejas == 2){
            resultado = 2;
        }
        if(parejas == 1){
            resultado = 1;
        }
        
        return resultado;
    }

    public static void main(String[] args) {
        int[] dados = lanzarDados(5);
        int resultado = evaluarTirada(dados);

        for(int i = 0;i<dados.length;i++){
            System.out.print(dados[i] + ",");
        }
        System.out.println("Codigo resultado: " + resultado);
    }
}