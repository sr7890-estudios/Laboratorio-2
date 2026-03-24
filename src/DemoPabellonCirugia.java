import java.util.Scanner;

public class DemoPabellonCirugia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        PabellonCirugia[] lista = new PabellonCirugia[6];

        for (int i = 0; i < 6; i++) {
            System.out.println("Pabellon " + (i + 1));

            System.out.print("Número: ");
            int numero = sc.nextInt();
            sc.nextLine();

            System.out.print("Especialidad: ");
            String especialidad = sc.nextLine();

            lista[i] = new PabellonCirugia(numero, especialidad);
        }


        for (int i = 0; i < 6; i++) {
            if (i % 2 == 0) {
                lista[i].setEstado(Estado.OCUPADO);
            }
        }


        System.out.println("\nDatos:");
        for (int i = 0; i < 6; i++) {
            System.out.println(lista[i]);
        }


        System.out.println("\nRepetidos:");
        for (int i = 0; i < 6; i++) {
            for (int j = i + 1; j < 6; j++) {
                if (lista[i].equals(lista[j])) {
                    System.out.println("Iguales en posiciones " + (i+1) + " y " + (j+1));
                }


            }
        }
    }
}