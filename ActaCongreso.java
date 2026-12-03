
import java.util.ArrayList;

public class ActaCongreso extends PublicacionAcademica {

    private String nombreSimposio;
    private String ciudadSede;

    public ActaCongreso(String titulo, String fechaPublicacion,
                        ArrayList<String> autores,
                        String nombreSimposio, String ciudadSede) {

        super(titulo, fechaPublicacion, autores);
        this.nombreSimposio = nombreSimposio;
        this.ciudadSede = ciudadSede;
    }

    @Override
    public boolean validarIndexacion() {
        return nombreSimposio != null &&
                !nombreSimposio.isBlank();
    }

    @Override
    public String generarCitacion() {
        return String.join(", ", autores) +
                ", \"" + titulo + "\", en " +
                nombreSimposio + ", " + ciudadSede +
                ", " + fechaPublicacion + ".";
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- ACTA DE CONGRESO ---");
        super.mostrarInformacion();
        System.out.println("Nombre del simposio: " + nombreSimposio);
        System.out.println("Ciudad sede: " + ciudadSede);
    }
}
