/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;
import entidades.Estudiante;
import datos.ArchivoDatos;
import java.util.ArrayList;
/**
 *
 * @author MATIAS
 */
public class LogicaEstudiante {
    private final ArchivoDatos gestorDatos;
    
    public LogicaEstudiante() {
        this.gestorDatos = new ArchivoDatos();
    }
    public boolean registrarEstudiante(Estudiante e) {
        return gestorDatos.escribirArchivo(e); // escribirArchivo(): Llama al método de la capa de datos para guardar el objeto.
    }
    public ArrayList<Estudiante> obtenerListaEstudiantes() {
        return gestorDatos.leerArchivo(); // leerArchivo(): Llama a la capa de datos para recuperar todos los registros.
    }
    public boolean eliminarEstudiante(String codigoABuscar) {
        datos.ArchivoDatos gestor = new datos.ArchivoDatos();
        ArrayList<entidades.Estudiante> lista = gestor.leerArchivo();
        boolean encontrado = false;
        
        for (int i = 0; i < lista.size(); i++) { // size(): Obtiene la cantidad total de elementos guardados en la lista.
            if (lista.get(i).getCodigo().equals(codigoABuscar)) { // Se empieza a buscar el estudiante a eliminar.
                lista.remove(i); //Elimina de la memoria RAM el estudiante que se encuentra en la posición 'i'.
                encontrado = true;
                break;
            }
        }

        if (encontrado) {
            // sobrescribirArchivo(): Envía la lista sin el estudiante eliminado para que reemplace el archivo viejo.
            return gestor.sobrescribirArchivo(lista);
        }
        return false;
    }
}
