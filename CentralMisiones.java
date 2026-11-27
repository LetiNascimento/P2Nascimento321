package service;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import model.CSVSerializable;
import persistence.Persistible;
import exceptions.ElementoDuplicadoException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.Comparator;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import util.Calculador;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.ObjectInputStream;

public class CentralMisiones<T extends CSVSerializable & Serializable & Comparable<T>> implements Administrable<T>, Persistible<T>, Iterable<T> {

    private List<T> elementos = new ArrayList<>();

    public CentralMisiones() {
        this.elementos = new ArrayList<>();
    }

    @Override
    public void agregar(T elemento) {
        if (elementos.contains(elemento)) {
            throw new ElementoDuplicadoException("El elemento ya existe");
        }
        elementos.add(elemento);
    }

    @Override
    public void agregarTodos(List<? extends T> elementos) {
        for (T elemento : elementos) {
            agregar(elemento);
        }
    }

    @Override
    public int cantidad() {
        return elementos.size();
    }

    @Override
    public List<T> obtenerTodos() {
        return new ArrayList<>(elementos);
    }

    @Override
    public List<T> filtrar(Predicate<? super T> criterio) {
        List<T> resultado = new ArrayList<>();

        for (T elemento : elementos) {
            if (criterio.test(elemento)) {
                resultado.add(elemento);
            }
        }

        return resultado;
    }

    @Override
    public int contar(Predicate<? super T> criterio) {
        int cantidad = 0;

        for (T elemento : elementos) {
            if (criterio.test(elemento)) {
                cantidad++;
            }
        }

        return cantidad;
    }

    @Override
    public int actualizar(Predicate<? super T> criterio, Consumer<? super T> accion) {
        int cantidad = 0;

        for (T elemento : elementos) {
            if (criterio.test(elemento)) {
                accion.accept(elemento);
                cantidad++;
            }
        }

        return cantidad;
    }

    @Override
    public int eliminarSi(Predicate<? super T> criterio) {
        int cantidad = 0;
        Iterator<T> iterador = elementos.iterator();

        while (iterador.hasNext()) {
            T elemento = iterador.next();

            if (criterio.test(elemento)) {
                iterador.remove();
                cantidad++;
            }

        }
        return cantidad;
    }

    @Override
    public void ordenar() {
        elementos.sort(null);

    }

    @Override
    public void ordenar(Comparator<? super T> comparador) {
        elementos.sort(comparador);

    }

    @Override
    public <R> List<R> transformar(Function<? super T, ? extends R> transformacion) {
        List<R> resultado = new ArrayList<>();
        for (T elemento : elementos) {
            resultado.add(transformacion.apply(elemento));

        }
        return resultado;

    }

    @Override
    public Iterator<T> iterator() {
        return elementos.iterator();
    }

    public double acumular(Predicate<? super T> criterio, Calculador<? super T> calculador) {
        double total = 0;

        for (T elemento : elementos) {
            if (criterio.test(elemento)) {
                total +=
                calculador.calcular(elemento);
            }
        }
        return total;
    }

    @Override
    public void guardarBinario(String ruta) throws IOException {
        try (ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(ruta))) {
            salida.writeObject(elementos);
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public void cargarBinario(String ruta) throws IOException, ClassNotFoundException {
        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(ruta))) {
            elementos = (List<T>) entrada.readObject();
        }
    }

    @Override
    public void guardarCSV(String ruta, String encabezado) throws IOException {
        try (BufferedWriter salida = new BufferedWriter(new FileWriter(ruta))) {
            salida.write(encabezado);
            salida.newLine();

            for (T elemento : elementos) {
                salida.write(elemento.toCSV());
                salida.newLine();
            }
        }
    }

    @Override
    public void cargarCSV(String ruta, Function<String, ? extends T> conversor) throws IOException {
        try (BufferedReader entrada = new BufferedReader(new FileReader(ruta))) {
            entrada.readLine();

            String linea;

            while ((linea = entrada.readLine()) != null) {
                elementos.add(conversor.apply(linea));
            }
        }
    }

    @Override
    public void exportarReporte(String ruta, String titulo, Predicate<? super T> criterio,
            Function<? super T, String> formateador) throws IOException {
        try (BufferedWriter salida = new BufferedWriter(new FileWriter(ruta))) {
            salida.write(titulo);
            salida.newLine();
            salida.write("----------------------------");
            salida.newLine();
            salida.newLine();

            for (T elemento : elementos) {
                if (criterio.test(elemento)) {
                    salida.write(formateador.apply(elemento));
                    salida.newLine();
                }
            }
        }
   }
}
