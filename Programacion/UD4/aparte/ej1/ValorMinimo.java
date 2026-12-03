public class ValorMinimo {
    public static void main(String[] args) {
        int[] arrayNum = {4,8,9,2,3,1,6,0};

        System.out.println(obtenerValorMinimo(arrayNum));
    }

    public static int obtenerValorMinimo(int[] array){
        int minimo = 0;
        if(array == null || array.length == 0) {
            throw new IllegalArgumentException("El array no puede estar vacío o ser nulo");
        }

        int min = array[0];

        for(int i = 1; i< array.length; i++) {
            if(array[i] < min) {
                min = array[i];
            }
        }
        return min;
    }
}