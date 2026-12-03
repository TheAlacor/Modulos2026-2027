public class EsPicoDeTres {
    public static boolean esPicoDeTres(int numero){
        boolean tres = false;
        if(numero < 100 && numero > 999){
            tres = false;
        }

        int primero = 0,segundo = 0,tercero = 0;

        tercero = numero % 10;
        numero /= 10;
        segundo = numero % 10;
        primero = numero / 10;

        if(primero < segundo && segundo > tercero){
            tres = true;
        }
        return tres;
    }

    public static void main(String[] args){
        System.out.println("9190" + esPicoDeTres(9190));
        System.out.println("232" + esPicoDeTres(232));
        System.out.println("7878" + esPicoDeTres(7879));
    }
}