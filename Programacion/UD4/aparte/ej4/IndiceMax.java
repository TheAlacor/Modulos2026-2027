public class IndiceMax {
    public static void main(String[] args) {
        int[] arrayNum = {4,8,9,2,3,1,6,0};

        System.out.println(obtenerIndiceMax(arrayNum));
    }

    public static int obtenerIndiceMax(int[] array){
        if(array == null || array.length == 0) {
            throw new IllegalArgumentException("El array no puede estar vacío o ser nulo");
        }
        int indice = 0;
        int max = array[0];

        for(int i = 1; i< array.length; i++) {
            if(array[i] > max) {
                max = array[i];
                indice = i;
            }
        }
        return indice;
    }
}