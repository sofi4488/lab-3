import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDate;

public class DemoVeterinaria {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArrayList<PacienteMascota> listaPacientes = new ArrayList<>();

        listaPacientes.add(new PacienteMascota("Queso", Especie.CANINO, 27, "Jose", LocalDate.of(2026, 4, 15)));
        listaPacientes.add(new PacienteMascota("Lunita", Especie.FELINO, 6, "Javiera", LocalDate.of(2026, 5, 10)));
        listaPacientes.add(new PacienteMascota("Limonsito", Especie.EXÓTICO, 4, "Luis", LocalDate.of(2026, 6, 5)));

       int opcion;
       do {
           System.out.println("---Menú Veterinaria---");
           System.out.println("1. Listar Pacientes");
           System.out.println("2. Días Para Vacuna");
           System.out.println("3. Actualizar Nombre Red (a Letirinaria)");
           System.out.println("4. Salir");

           System.out.println("Seleccione una opción");
           opcion = teclado.nextInt();

           switch (opcion){
               case 1: for (PacienteMascota p : listaPacientes){
                   System.out.println(p.toString());
               } break;
               case 2: for (PacienteMascota p : listaPacientes){
                   p.diasParaVacuna();
               } break;
               case 3: PacienteMascota.actualizarNombreRed("Letirinaria"); break;
               case 4:
                   System.out.println("Saliendo del programa"); break;
               default:
                   System.out.println("Opción no valida");
           }


       } while (opcion !=4);





    }
}