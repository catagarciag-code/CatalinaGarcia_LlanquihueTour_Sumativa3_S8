/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;
import java.util. ArrayList;
import model.Guia;
import model.Registrable;
import model. Vehiculo;
import model.AsignacionGuia;
/**
 * Clase gestora encargada de administrar la colección polimórfica de registros.
 * @author Catalina García Santana
 */
public class GestorRegistro {
    private ArrayList<Registrable> registros;
    
    //Constructor
    public GestorRegistro() {
        this.registros = new ArrayList<>();
    }
    
    //Agrega un nuevo elemento a la lista
    public void agregar(Registrable item) {
        registros.add(item);
    }
    
    //Genera el texto con el resumen de todos los registros
    public String generarResumen() {
        StringBuilder sb = new StringBuilder("=== RESUMEN DE REGISTROS ===\n\n");
        int cantGuias = 0;
        int cantVehiculos = 0;
        int cantAsignaciones = 0;
        
        //Recorre la lista de elementos
        for (Registrable item : registros) {
            sb.append(item.mostrarResumen()).append("\n");
            
            //Revisa el tipo de cada objeto
            if (item instanceof Guia) {
                cantGuias++;
                Guia g = (Guia) item;
                sb.append(" -> Especialidad: ").append(g.getEspecialidad()).append("\n\n");
            } else if (item instanceof Vehiculo) {
                cantVehiculos++;
                Vehiculo v = (Vehiculo) item;
                String tipo = (v.getCapacidad() >= 15) ? "Minibús grupal" : "Transporte privado";
                sb.append("   -> Categoría: ").append(tipo).append("\n\n");
            }
              else if (item instanceof AsignacionGuia) {
                cantAsignaciones++;
                AsignacionGuia a = (AsignacionGuia) item;
                sb.append(" -> Asignado a sector: ").append(a.getSector()).append("\n\n");
            }
           
        }
            //Totales finales
            sb.append("Total Guías: ").append(cantGuias)
              .append(" | Total Vehículos: ").append(cantVehiculos);
            sb.append(" | Total Asignaciones: ").append(cantAsignaciones);

       return sb.toString();
   }
}
