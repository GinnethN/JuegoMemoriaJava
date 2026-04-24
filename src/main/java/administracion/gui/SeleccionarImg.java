package administracion.gui;

import administracion.datos.GestorRecursos;
import administracion.modelo.RecursosCarta;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;
import java.util.List;
import javax.swing.ImageIcon;

public class SeleccionarImg extends JFrame {

    private int anchoPermitido= 200;
    private int altoPermitido= 200;
    private JLabel formato;
    private JLabel foto;
    private JButton cargarImg;
    private JButton btnverImg;
    private  GestorRecursos gestor;

public SeleccionarImg(GestorRecursos gestorRecibido){
    setTitle("Gestor de Imagenes");
    this.gestor = gestorRecibido; //Para usar el gestor
    setSize(400, 300);
    setLayout(null);
    //this.getContentPane().setBackground(java.awt.Color.WHITE); //Color
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

    inicializarComponentes();
}

 public void inicializarComponentes(){

     //Btn subir imagenes:
     cargarImg= new JButton("Cargar imagen (Max"+anchoPermitido+"x"+altoPermitido+"px)");
     cargarImg.setFont(new java.awt.Font("Segoe UI", 1, 14));
     cargarImg.setBackground(new java.awt.Color(39, 75, 199)); // Fondo boton
     cargarImg.setForeground(java.awt.Color.WHITE);
     cargarImg.setBorderPainted(false); // Para quitar el borde gris
     getContentPane().add(cargarImg);
     cargarImg.setBounds(40, 50, 300, 40);
     //Evento:
     cargarImg.addActionListener(e -> {
         seleccionarGuardarImg();
     });

     //Btn ver imagenes cargadas:
     btnverImg= new JButton("Ver imagenes cargadas");
     btnverImg.setFont(new java.awt.Font("Segoe UI", 1, 14));
     btnverImg.setBackground(new java.awt.Color(39, 75, 199)); // Fondo boton
     btnverImg.setForeground(java.awt.Color.WHITE);
     btnverImg.setBorderPainted(false); // Para quitar el borde gris
     getContentPane().add(btnverImg);
     btnverImg.setBounds(40, 100, 300, 40);

     //Evento:
     btnverImg.addActionListener(e ->{
         List<RecursosCarta> imagenes = gestor.getListaImagenes();

         if (!imagenes.isEmpty()) {
             // La ultima imagen cargada en el gestor
             RecursosCarta ultima = imagenes.get(imagenes.size() - 1);

             VerImg ventana = new VerImg(this, true, ultima.getRutaImagen());
             ventana.setVisible(true);
         } else {
             JOptionPane.showMessageDialog(this, "No hay imágenes en el gestor");
         }
     });
     getContentPane().add(btnverImg);


     //Formato aceptado:
     formato = new JLabel();
     formato.setFont(new java.awt.Font("Segoe UI", 1, 14));
     formato.setForeground(new java.awt.Color(204, 0, 0));
     formato.setText("Formatos aceptados: JPG y PNG");
     formato.setForeground(new java.awt.Color(39, 75, 199)); // Color texto
     formato.setHorizontalAlignment(SwingConstants.CENTER); // Centra el texto dentro del JLabel
     formato.setBounds(40, 140, 300, 40);
     getContentPane().add(formato);

     //Para añadir la foto al visualizador
     foto= new JLabel();
     foto.setBounds(100, 200, 200, 200);//Tamaño y posicion
     foto.setBorder(BorderFactory.createLineBorder(Color.GRAY)); //Borde
     //getContentPane().add(foto);

 }


 public void seleccionarGuardarImg(){
    // Invocar ventana exploradora archivos:
    JFileChooser buscador= new JFileChooser();

    //Filtro que solo admite imagenes:
     FileNameExtensionFilter filtro= new FileNameExtensionFilter("Imagenes JPG & PNG", "jpg","png");
     buscador.setFileFilter(filtro);
     int seleccionar= buscador.showOpenDialog(this);

     if (seleccionar == JFileChooser.APPROVE_OPTION){
         //Aqui podemos obtener el archivo seleccionado
         File archivo = buscador.getSelectedFile();
         RecursosCarta nuevaCarta= new RecursosCarta(1,archivo.getAbsolutePath(),archivo.getName());

         if (nuevaCarta.validarArchivo()){
             actualizarVista(nuevaCarta.getRutaImagen());
             /*Conexión con el visualizador:
             verImg visor = new verImg(this, true, nuevaCarta.getRutaImagen());
             visor.setVisible(true);*/
             gestor.agregarImagen(nuevaCarta);
             actualizarVista(nuevaCarta.getRutaImagen());
         }

     }
 }

    public void actualizarVista(String ruta){
    //Icono con la ruta
    ImageIcon icono = new ImageIcon(ruta);
    //escalar imagen para que no se desborde
        Image imagen = icono.getImage().getScaledInstance(anchoPermitido, altoPermitido, Image.SCALE_SMOOTH);
        foto.setIcon(new ImageIcon(imagen));
        foto.setText("");
    }
}
