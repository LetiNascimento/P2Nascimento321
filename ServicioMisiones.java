package app;

import java.util.List;
import model.Mision;
import model.TipoMision;
import model.EstadoMision;

public interface ServicioMisiones {

    static void mostrarMisiones(List<? extends Mision> misiones) {
        for (Mision mision : misiones) {
            System.out.println(mision);
        }
    }
    
    
    static void cargarMisionesDePrueba(List<? super Mision> misiones) {
        misiones.add(new Mision(104, "Luces de Vice City", "Ocean Beach", 15000, 3,
                TipoMision.PRINCIPAL,
                EstadoMision.PENDIENTE));
        misiones.add(new Mision(101, "Carrera nocturna", "Downtown", 8000, 2,
                TipoMision.CARRERA,
                EstadoMision.PENDIENTE));
        misiones.add(new Mision(106, "Entrega especial", "Port Vice City", 12000, 4,
                TipoMision.TRANSPORTE,
                EstadoMision.COMPLETADA));
        misiones.add(new Mision(103, "Entre las sombras", "Downtown", 20000, 5,
                TipoMision.SECUNDARIA,
                EstadoMision.EN_PROGRESO));
        misiones.add(new Mision(105, "El secreto de Leonida", "Everglades", 25000, 5,
                TipoMision.PRINCIPAL,
                EstadoMision.PENDIENTE));
        misiones.add(new Mision(102, "Un paseo por la costa", "Ocean Beach", 5000, 1,
                TipoMision.EXPLORACION,
                EstadoMision.COMPLETADA));
    }
}
