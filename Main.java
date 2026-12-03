
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<String> autoresArticulo = new ArrayList<>();
        autoresArticulo.add("Juan Perez");
        autoresArticulo.add("Maria Gomez");

        ArrayList<String> autoresCongreso = new ArrayList<>();
        autoresCongreso.add("Carlos Lopez");

        ArrayList<String> autoresTesis = new ArrayList<>();
        autoresTesis.add("Ana Martinez");

        ArticuloIndexado articulo = new ArticuloIndexado(
                "Inteligencia Artificial en la Educacion",
                "2025",
                autoresArticulo,
                4.5,
                "Q1"
        );

        ActaCongreso acta = new ActaCongreso(
                "Avances en Computacion",
                "2025",
                autoresCongreso,
                "Congreso Internacional de Informatica",
                "Buenos Aires"
        );

        TesisDoctoral tesis = new TesisDoctoral(
                "Sistemas Inteligentes Aplicados",
                "2024",
                autoresTesis,
                "Dr. Roberto Fernandez",
                "Universidad Nacional de Mendoza"
        );

        ArrayList<PublicacionAcademica> publicaciones =
                new ArrayList<>();

        publicaciones.add(articulo);
        publicaciones.add(acta);
        publicaciones.add(tesis);

        for (PublicacionAcademica publicacion : publicaciones) {

            publicacion.mostrarInformacion();

            System.out.println("Referencia bibliografica:");
            System.out.println(publicacion.generarCitacion());
        }
    }
}
