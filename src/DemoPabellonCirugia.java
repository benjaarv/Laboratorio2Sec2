import java.util.ArrayList;
import java.util.Scanner;

public class DemoPabellonCirugia {
    private ArrayList<PabellonCirugia> listaPabellones;

    public DemoPabellonCirugia() {
        this.listaPabellones = new ArrayList<>();
    }

    public static void main(String[] args) {
        DemoPabellonCirugia demo = new DemoPabellonCirugia();
        demo.procesa();
    }

    public void procesa() {
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 6; i++) {
            System.out.println("Ingreso de Pabellon " + (i + 1));
            System.out.print("Número: ");
            int num = sc.nextInt();
            sc.nextLine();
            System.out.print("Especialidad: ");
            String esp = sc.nextLine();

            listaPabellones.add(new PabellonCirugia(num, esp));
        }

        for (int i = 0; i < listaPabellones.size(); i++) {
            if (i % 2 == 0) {
                listaPabellones.get(i).setEstado(Estado.OCUPADO);
            }
        }

        System.out.println("\n- Listado de Pabellones ");
        for (PabellonCirugia p : listaPabellones) {
            System.out.println(p.toString());
        }
        System.out.println("\n- Hay otro pabellon igual? ");
        for (int i = 0; i < listaPabellones.size(); i++) {
            for (int j = i + 1; j < listaPabellones.size(); j++) {
                if (listaPabellones.get(i).equals(listaPabellones.get(j))) {
                    System.out.println("Pabellones iguales en las posiciones: " + i + " y " + j);
                }
            }
        }
    }
}