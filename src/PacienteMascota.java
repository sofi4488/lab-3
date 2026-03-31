import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class PacienteMascota {
    private String nombreMascota;
    private Especie especie;
    private int pesoIdeal;
    private String nombreDueño;
    private LocalDate fechaProximaVacuna;
    private static String nombreRedVeterinaria = "VetPlus";

    public PacienteMascota (String nombreMascota, Especie especie, int pesoIdeal, String nombreDueño, LocalDate fechaProximaVacuna){
        this.nombreMascota = nombreMascota;
        this.especie = especie;
        this.pesoIdeal = pesoIdeal;
        this.nombreDueño = nombreDueño;
        this.fechaProximaVacuna = fechaProximaVacuna;
    }

    public void diasParaVacuna(){
        LocalDate hoy = LocalDate.now();
        long diasRestantes = ChronoUnit.DAYS.between(hoy, fechaProximaVacuna);
        System.out.println("Mascota: " + nombreMascota);
        System.out.println("Especie: " + especie);
        System.out.println("Días para su vacuna: " + diasRestantes);
    }
    public static void actualizarNombreRed(String nuevoNombre){
        nombreRedVeterinaria = nuevoNombre;
    }
    public  String toString(){
        return "Red: " + nombreRedVeterinaria + " Especie: " + especie + " Dueño: " + nombreDueño + " Fecha vacuna: " + fechaProximaVacuna;
    }
}
