package app;

import config.AppConfig;
import exceptions.ElementoDuplicadoException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.Mision;
import service.CentralMisiones;
import model.EstadoMision;
import model.TipoMision;

public class main {

    public static void main(String[] args) {
        try {
            CentralMisiones<Mision> central = new CentralMisiones<>();
            
            List<Mision> misionesDemo = new ArrayList<>();
            
            ServicioMisiones.cargarMisionesDePrueba(misionesDemo);
            
            central.agregarTodos(misionesDemo);
            
            System.out.println("MISIONES CARGADAS:");
            for (Mision m : central) {
                System.out.println(m);
            }
            
            // 1. Misiones pendientes
            System.out.println("\nMISIONES PENDIENTES:");
            central.filtrar(m -> m.getEstado() == EstadoMision.PENDIENTE)
                    .forEach(m -> System.out.println(m));
            
            
            // 2. Pendientes con recompensa >= 10000
            System.out.println("\nMISIONES PRIORITARIAS:");
            central.filtrar(m -> m.getEstado() == EstadoMision.PENDIENTE && m.getRecompensa() >= 10000)
                    .forEach(m -> System.out.println(m));
                    
            // 3. Downtown u Ocean Beach
            System.out.println("\nMISIONES EN ZONAS CENTRALES:");
            central.filtrar( m -> m.getUbicacion().equals("Downtown") || m.getUbicacion().equals("Ocean Beach"))
                    .forEach(m -> System.out.println(m));
            
            
            // 4. Misiones difíciles no completadas
            int dificiles = central.contar(m -> m.getDificultad() >= 4 && m.getEstado() != EstadoMision.COMPLETADA);
            System.out.println("Misiones dificiles: " + dificiles);
            
            
            // 5. Incrementar recompensa un 20%
            int bonificadas = central.actualizar(
                    m -> m.getEstado() == EstadoMision.PENDIENTE && m.getDificultad() >= 3,
                    m -> m.setRecompensa(m.getRecompensa() *1.20)
            );
            System.out.println("Misiones bonificadas: " + bonificadas);
            
            // 6. Completar misiones en progreso
            int completadas = central.actualizar(
                    m -> m.getEstado() == EstadoMision.EN_PROGRESO,
                    m -> m.setEstado(EstadoMision.COMPLETADA)
 /* Lambda: accion */
            );
            System.out.println("Misiones finalizadas: " + completadas);
            
            // 7. Obtener nombres
            List<String> nombres = central.transformar(m -> m.getNombre());
            nombres.forEach(nombre -> System.out.println(nombre));
            
            // 8. Obtener recompensas
            List<Double> recompensas = central.transformar(m -> m.getRecompensa());
            recompensas.forEach(recompensa -> System.out.println(recompensa));
            
            // 9. Recompensa total pendiente
            double totalPendiente = central.acumular(
                    m -> m.getEstado() == EstadoMision.PENDIENTE,
                    m -> m.getRecompensa()
 
            );
            System.out.println("Total pendiente: $" + totalPendiente);
            
            // 10. Recompensa potencial de las principales
            double totalPotencial = central.acumular(
                    m -> m.getTipo()== TipoMision.PRINCIPAL,
                    m -> m.getRecompensa() * 1.10
 
            );
            System.out.println("Total potencial: $" + totalPotencial);
            
            // 11. Orden natural
            central.ordenar();
            central.forEach(m -> System.out.println(m));
            
            // 12. Orden por recompensa descendente
            central.ordenar((m1, m2) -> Double.compare(m2.getRecompensa(), m1.getRecompensa()));
            central.forEach(m -> System.out.println(m));
            
            
            // 13. Orden por ubicacion y dificultad
            central.ordenar((m1, m2) -> {
                int comparacion = m1.getUbicacion().compareTo(m2.getUbicacion());
                if (comparacion != 0){
                    return comparacion;
                }
                return Integer.compare(m2.getDificultad(), m1.getDificultad());
            });
            central.forEach(m -> System.out.println(m));
            
            
            // 14. Exportar reporte personalizado
            central.exportarReporte(
                    AppConfig.ARCHIVO_TXT,
                    AppConfig.TITULO_REPORTE,
                    m -> m.getEstado() == EstadoMision.PENDIENTE && m.getRecompensa() >= 10000,
                    m -> "[" + m.getId() + "]" + m.getNombre() + " - $" + m.getRecompensa()
            );
            
            
            
            // 15. Persistencia binaria
            central.guardarBinario(AppConfig.ARCHIVO_BINARIO);
            
            CentralMisiones<Mision> recuperadaBinario = new CentralMisiones<>();
            recuperadaBinario.cargarBinario(AppConfig.ARCHIVO_BINARIO);
            recuperadaBinario.forEach(m -> System.out.println(m));
            
            
            
            // 16. Persistencia CSV
            central.guardarCSV(AppConfig.ARCHIVO_CSV, Mision.getCSVHeader());
            CentralMisiones<Mision> recuperadaCSV = new CentralMisiones<>();
            recuperadaCSV.cargarCSV(AppConfig.ARCHIVO_CSV, linea -> Mision.fromCSV(linea));
            recuperadaCSV.forEach(m -> System.out.println(m));
            
            
            
            // 17. Eliminar misiones completadas
            int eliminadas = central.eliminarSi(m -> m.getEstado() == EstadoMision.COMPLETADA);
            System.out.println("Misiones eliminadas: " + eliminadas);
            System.out.println("Misiones restantes: " + central.cantidad());
            ServicioMisiones.mostrarMisiones(central.obtenerTodos());
            
            
            // 18. Prueba de wildcards
            List<Object> destinoGenerico = new ArrayList<>();
            ServicioMisiones.cargarMisionesDePrueba(destinoGenerico);
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error de archivo: " + e.getMessage());
        } catch (ElementoDuplicadoException e) {
            System.err.println(e.getMessage());

        }
    }
}