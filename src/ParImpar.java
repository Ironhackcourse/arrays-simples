public class ParImpar
{
    public static void main(String[] args)
    {
        int[] numeros = new int[20];
        int cantidadPares = 0;
        int cantidadImpares = 0;

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = i + 1;
        }

        for (int numero : numeros) {
            if (numero % 2 == 0) {
                System.out.println(numero + " es par");
                cantidadPares++;
            } else {
                System.out.println(numero + " es impar");
                cantidadPares++;
            }
        }
    }
}
