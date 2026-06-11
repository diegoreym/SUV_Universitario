/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;
import entidades.Estudiante;
import java.io.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;
/**
 *
 * @author MATIAS
 */
public class ArchivoDatos {
    private final String RUTA_ARCHIVO = "estudiantes.txt";
    public boolean escribirArchivo(Estudiante e) {
        try (FileOutputStream fos = new FileOutputStream(RUTA_ARCHIVO, true); DataOutputStream dos = new DataOutputStream(fos)) {
        // FileOutputStream(): Abre la conexión física con el archivo.
        // DataOutputStream(): Actúa como filtro para poder escribir tipos de datos primitivos de Java directamente.
            dos.writeUTF(e.getCodigo());
            dos.writeUTF(e.getNombres());
            dos.writeUTF(e.getApellidos());
            dos.writeUTF(e.getCarrera());
            dos.writeInt(e.getCiclo());
            dos.writeUTF(e.getTelefono());
            return true;

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,"Error al intentar escribir en el archivo:\n" + ex.getMessage(),"Error de Archivo",JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public ArrayList<Estudiante> leerArchivo() {
        ArrayList<Estudiante> lista = new ArrayList<>(); // ArrayList: Crea una lista dinámica en memoria RAM para almacenar los objetos recuperados.
        File archivo = new File(RUTA_ARCHIVO);

        if (!archivo.exists()) {    // exists(): Verifica si el archivo físico ya ha sido creado en el disco duro.
            return lista;
        }

        try (FileInputStream archivoLectura = new FileInputStream(archivo); DataInputStream LecturaDatos = new DataInputStream(archivoLectura)) {
        // FileInputStream: Abre el flujo de entrada para leer bytes del archivo.
        // DataInputStream: Filtro para interpretar los bytes leídos como datos primitivos.
            while (true) {
                try {
                    String cod = LecturaDatos.readUTF();
                    String nom = LecturaDatos.readUTF();
                    String ape = LecturaDatos.readUTF();
                    String car = LecturaDatos.readUTF();
                    int cic = LecturaDatos.readInt();
                    String cel = LecturaDatos.readUTF();

                    lista.add(new Estudiante(cod, nom, ape, car, cic, cel));
                } catch (EOFException ex) { // EOFException se lanza cuando se llega al Final del Archivo (End Of File).
                    break;
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,"Error al intentar leer el archivo:\n" + ex.getMessage(),"Error de Archivo",JOptionPane.ERROR_MESSAGE);
        }

        return lista;
    }
    public boolean sobrescribirArchivo(ArrayList<Estudiante> listaActualizada) {
        try (FileOutputStream fos = new FileOutputStream(RUTA_ARCHIVO, false); DataOutputStream dos = new DataOutputStream(fos)) {
            // FileOutputStream(..., false): El parámetro 'false' indica que el archivo se sobrescribirá desde cero, borrando lo anterior.
            for (Estudiante e : listaActualizada) {
                dos.writeUTF(e.getCodigo());
                dos.writeUTF(e.getNombres());
                dos.writeUTF(e.getApellidos());
                dos.writeUTF(e.getCarrera());
                dos.writeInt(e.getCiclo());
                dos.writeUTF(e.getTelefono());
            }
            return true;

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,"Error crítico al actualizar la base de datos:\n" + ex.getMessage(),"",JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
}
