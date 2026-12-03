public class EsOndulante {
    public static boolean esOndulante(int numero) {
        boolean ondulante = true;

        if (numero >= 100) {
            int ultimo = numero % 10;
            numero = numero / 10;

            int penultimo = numero % 10;
            numero = numero / 10;

            if (ultimo == penultimo) {
                ondulante = false;
            }

            while (numero > 0 && ondulante) {
                int actual = numero % 10; // Solo el digito actual

                if (actual != ultimo) {
                    ondulante = false;
                } else {
                    ultimo = penultimo;
                    penultimo = actual;
                    numero = numero / 10; // Quita el ultimo digito para avanzar
                }
            }
        } else {
            ondulante = false; // Si tiene menos de 3 digitos, no es valido
        }

        return ondulante;
    }

    public static void main(String[] args) {
        System.out.println("91919 -> " + esOndulante(91919)); // Ahora si da true
    }
}