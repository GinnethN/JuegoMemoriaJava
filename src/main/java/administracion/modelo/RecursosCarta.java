package administracion.modelo;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RecursosCarta {

    private int id_Imagen;
    private String rutaImagen;
    private String nombreImagen;
    private Boolean cartatActiva;

    //Constructor validar ruta de las imagenes:
     public RecursosCarta(int id, String rutaImagen, String nombreImagen){
         this.id_Imagen= id;
         this.rutaImagen= rutaImagen;
         this.nombreImagen= nombreImagen;
         this.cartatActiva= true;
     }


    public boolean validarArchivo(){
        return rutaImagen != null && !rutaImagen.isEmpty();
    }

}
