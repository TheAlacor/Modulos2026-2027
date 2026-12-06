public class Retos {
    public static int contarMayoresQueMedia(int[] array){
        int total = 0;
        if(array == null || array.length == 0){
            total = -1;
        }

        double media = 0;
        for(int i = 0; i<array.length;i++){
            media = media + array[i];
        }
        System.out.println("Suma: " + media);
        media /= (double) array.length;
        System.out.println("Media" + media);

        for(int j = 0; j< array.length;j++){
            if(media < array[j]){
                total++;
            }
        }
        return total;
    }

    public static void main(String[] )
}