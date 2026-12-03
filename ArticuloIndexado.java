
import java.util.ArrayList;

public class ArticuloIndexado extends PublicacionAcademica {

    private double factorImpacto;
    private String cuartil;

    public ArticuloIndexado(String titulo, String fechaPublicacion,
                            ArrayList<String> autores,
                            double factorImpacto, String cuartil) {

        super(titulo, fechaPublicacion, autores);
        this.factorImpacto = factorImpacto;
        this.cuartil = cuartil;
    }

    @Override
    public boolean validarIndexacion() {
        return factorImpacto > 0 &&
                cuartil.matches("(?i)Q[1-4]");
    }

    @Override
    public String generarCitacion() {
        return String.join(", ", autores) +
                " (" + fechaPublicacion + "). " +
                titulo + ". Revista científica. " +
                "Factor de impacto: " + factorImpacto +
                ", " + cuartil + ".";
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- ARTICULO INDEXADO ---");
        super.mostrarInformacion();
        System.out.println("Factor de impacto: " + factorImpacto);
        System.out.println("Cuartil: " + cuartil);
    }
}
