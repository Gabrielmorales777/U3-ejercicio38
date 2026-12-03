
import java.util.ArrayList;

public class TesisDoctoral extends PublicacionAcademica {

    private String nombreDirector;
    private String universidadOtorgante;

    public TesisDoctoral(String titulo, String fechaPublicacion,
                         ArrayList<String> autores,
                         String nombreDirector,
                         String universidadOtorgante) {

        super(titulo, fechaPublicacion, autores);
        this.nombreDirector = nombreDirector;
        this.universidadOtorgante = universidadOtorgante;
    }

    @Override
    public boolean validarIndexacion() {
        return universidadOtorgante != null &&
                !universidadOtorgante.isBlank();
    }

    @Override
    public String generarCitacion() {
        return String.join(", ", autores) +
                " (" + fechaPublicacion + "). " +
                titulo + " [Tesis doctoral, " +
                universidadOtorgante + "].";
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- TESIS DOCTORAL ---");
        super.mostrarInformacion();
        System.out.println("Director: " + nombreDirector);
        System.out.println("Universidad: " + universidadOtorgante);
    }
}
