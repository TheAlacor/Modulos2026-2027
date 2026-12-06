import java.util.Scanner;
public class PanelControl {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int[] temps = temperaturas(7,sc);

        recuento(temps);

        
    }

    public static int[] temperaturas(int total,Scanner sc){
        int[] array = new int[total];

        for(int i=0;i<array.length;i++){
            System.out.println(i+"º temperatura: ");
            array[i] = sc.nextInt();
        }
        return array;

    }

    public static void recuento(int[] array){
        int suma =0;
        int max = 0;
        int min = array.length;

        for(int temp : array){
            suma += temp;
            if(max < temp){
                max = temp;
            }
            if(min > temp){
                min = temp;
            }
        }

        System.out.println("SUMA TOTAL : " + suma + "MAXIMO : " + max + "MINIMO : " + min);
    }

    public static int limite(int[] array){
        int limite = 0,i = 0,contador = 0;
        while(limite > 25){
            limite = array[i];
            if(limite > 25){
                contador++;
            }
            else{
                throw new IllegalArgumentException("La temperatura es igual o inferior que 25");
            }
                
            i++;
        }
        return contador;
    }
}