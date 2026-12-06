import java.util.Scanner;

public class VerticeTriangulo{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Elige hacia donde apunta el vertice:");
        System.out.println("1. Arriba");
        System.out.println("2. Abajo");
        System.out.println("3. Izquierda");
        System.out.println("4. Derecha");
        System.out.print("Opcion: ");
        int opcion = sc.nextInt();

        System.out.print("Introduce la altura (por ejemplo 4): ");
        int altura = sc.nextInt();

        System.out.print("Introduce el caracter de relleno: ");
        char relleno = sc.next().charAt(0);

        if (altura <= 0) {
            System.out.println("La altura debe ser mayor que 0.");
            sc.close();
            return;
        }

        switch (opcion) {
            case 1:
                piramideArriba(altura, relleno);
                break;
            case 2:
                piramideAbajo(altura, relleno);
                break;
            case 3:
                piramideIzquierda(altura, relleno);
                break;
            case 4:
                piramideDerecha(altura, relleno);
                break;
            default:
                System.out.println("Opcion no valida.");
                break;
        }

        sc.close();
    }

    public static void piramideArriba(int h, char c) {
        for (int i = 0; i < h; i++) {
            for (int e = 0; e < h - 1 - i; e++) {
                System.out.print(" ");
            }
            for (int k = 0; k < 2 * i + 1; k++) {
                System.out.print(c);
            }
            System.out.println();
        }
    }

    public static void piramideAbajo(int h, char c) {
        for (int i = 0; i < h; i++) {
            for (int e = 0; e < i; e++) {
                System.out.print(" ");
            }
            for (int k = 0; k < 2 * (h - i) - 1; k++) {
                System.out.print(c);
            }
            System.out.println();
        }
    }

    public static void piramideIzquierda(int h, char c) {
        for (int i = 0; i < h; i++) {
            for (int e = 0; e < h - 1 - i; e++) {
                System.out.print(" ");
            }
            for (int k = 0; k < i + 1; k++) {
                System.out.print(c);
            }
            System.out.println();
        }
    }

    public static void piramideDerecha(int h, char c) {
        for (int i = 0; i < h; i++) {
            for (int k = 0; k < i + 1; k++) {
                System.out.print(c);
            }
            System.out.println();
        }
        for (int i = h - 2; i >= 0; i--) {
            for (int k = 0; k < i + 1; k++) {
                System.out.print(c);
            }
            System.out.println();
        }
    }
}