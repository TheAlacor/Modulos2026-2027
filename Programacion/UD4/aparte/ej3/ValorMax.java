public class ValorMax {
    public static void main(String[] args) {
        int[] arrayNum = {4,8,9,2,3,1,6,0};

        System.out.println(obtenerValorMaximo(arrayNum));
    }

    public static int obtenerValorMaximo(int[] array){
        int minimo = 0;
        if(array == null || array.length == 0) {
            throw new IllegalArgumentException("El array no puede estar vacío o ser nulo");
        }

        int max = array[0];

        for(int i = 1; i< array.length; i++) {
            if(array[i] > max) {
                max = array[i];
            }
        }
        return max;
    }
}