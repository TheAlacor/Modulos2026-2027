public class LogicaCarton {
    public static boolean marcarNumero(int[][] carton, int numero) {
        boolean marcado = false;
        for(int i = 0;i<carton.length && !marcado;i++) {
            for(int j = 0;j< carton[i].length && !marcado;j++){
                if(carton[i][j] == numero){
                    carton[i][j] = -1;
                    marcado = true;
                }
            }
        }
        return marcado;
    }
}