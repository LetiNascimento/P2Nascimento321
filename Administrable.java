package service;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.Comparator;
import java.util.function.Function;

public interface Administrable<T> {

    /**
     * Agrega un elemento.
     *
     * @param item elemento que se desea agregar
     */
    void agregar(T elemento);

    void agregarTodos(List<? extends T> elementos);

    int cantidad();

    List<T> obtenerTodos();

    /**
     * Devuelve una lista con los elementos que cumplen el criterio recibido.
     *
     * @param criterio condición que deben cumplir los elementos
     * @return lista de elementos que cumplen el criterio
     */
    List<T> filtrar(Predicate<? super T> criterio);

    int contar(Predicate<? super T> criterio);

    int actualizar(
            Predicate<? super T> criterio,
            Consumer<? super T> accion
    );

    int eliminarSi(Predicate<? super T> criterio);

    void ordenar();

    void ordenar(Comparator<? super T> comparador);
    
    <R> List<R> transformar(Function<? super T, ? extends R> transformacion);

}
