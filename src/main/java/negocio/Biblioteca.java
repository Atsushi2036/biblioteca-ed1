package negocio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;
import java.util.function.ToIntFunction;
import modelo.Estudiante;
import modelo.Libro;
import modelo.Prestatario;
import modelo.Transaccion;

public final class Biblioteca {
    private final ListaG<Libro> libros = new ListaG<>();
    private final ListaG<Estudiante> estudiantes = new ListaG<>();
    private final ListaG<Prestatario> prestatarios = new ListaG<>();
    private final ListaG<Transaccion> transacciones = new ListaG<>();
    private final Set<Integer> librosPrestados = new HashSet<>();

    public Iterable<Libro> libros() { return libros; }
    public Iterable<Estudiante> estudiantes() { return estudiantes; }
    public Iterable<Prestatario> prestatarios() { return prestatarios; }
    public Iterable<Transaccion> transacciones() { return transacciones; }
    public String textoLibros() { return libros.toString(); }
    public String textoEstudiantes() { return estudiantes.toString(); }
    public String textoPrestatarios() { return prestatarios.toString(); }
    public String textoTransacciones() { return transacciones.toString(); }

    public Libro buscarLibro(int codigo) { return buscar(libros, Libro::getCodigo, codigo, "libro"); }
    public Estudiante buscarEstudiante(int registro) {
        return buscar(estudiantes, Estudiante::getRegistro, registro, "estudiante");
    }
    public Prestatario buscarPrestatario(int codigo) {
        return buscar(prestatarios, Prestatario::getcod, codigo, "prestatario");
    }

    public void añadirLibro(Libro libro) { añadir(libros, libro); }
    public void añadirEstudiante(Estudiante estudiante) { añadir(estudiantes, estudiante); }
    public void añadirPrestatario(Prestatario prestatario) { añadir(prestatarios, prestatario); }
    public void modificarLibro(Libro libro) { modificar(libros, libro); }
    public void modificarEstudiante(Estudiante estudiante) { modificar(estudiantes, estudiante); }
    public void modificarPrestatario(Prestatario prestatario) { modificar(prestatarios, prestatario); }

    public void eliminarLibro(int codigo) {
        Libro libro = buscarLibro(codigo);
        comprobarHistorial(Transaccion::getCodLibro, codigo);
        libros.Eliminar(libro);
    }

    public void eliminarEstudiante(int registro) {
        Estudiante estudiante = buscarEstudiante(registro);
        comprobarHistorial(Transaccion::getRegEst, registro);
        estudiantes.Eliminar(estudiante);
    }

    public void eliminarPrestatario(int codigo) {
        Prestatario prestatario = buscarPrestatario(codigo);
        comprobarHistorial(Transaccion::getCodPrestatario, codigo);
        prestatarios.Eliminar(prestatario);
    }

    public boolean estaDisponible(Libro libro) {
        return !librosPrestados.contains(libro.getCodigo());
    }

    public void prestar(int codigoLibro, int registro, int codigoPrestatario,
                       LocalDate fecha, LocalDate vencimiento, LocalTime hora, String observacion) {
        registrarTransaccion(codigoLibro, registro, codigoPrestatario, fecha,
                vencimiento, hora, observacion, null);
    }

    public void registrarTransaccion(int codigoLibro, int registro, int codigoPrestatario,
                                     LocalDate fecha, LocalDate vencimiento, LocalTime hora,
                                     String observacion, LocalDate devolucion) {
        Libro libro = buscarLibro(codigoLibro);
        if (!estaDisponible(libro)) {
            throw new IllegalArgumentException("El libro ya tiene un préstamo pendiente.");
        }
        Transaccion transaccion = new Transaccion(buscarEstudiante(registro), libro,
                buscarPrestatario(codigoPrestatario), transacciones.cantidad() + 1,
                fecha, vencimiento, hora, observacion);
        if (devolucion == null) {
            librosPrestados.add(codigoLibro);
        } else {
            transaccion.devolver(devolucion);
        }
        transacciones.Insertar(transaccion);
    }

    public void devolver(int id, LocalDate fecha) {
        Transaccion transaccion = buscar(transacciones, Transaccion::getId, id, "préstamo");
        transaccion.devolver(fecha);
        librosPrestados.remove(transaccion.getCodLibro());
    }

    private void comprobarHistorial(ToIntFunction<Transaccion> clave, int codigo) {
        for (Transaccion transaccion : transacciones) {
            if (clave.applyAsInt(transaccion) == codigo) {
                throw new IllegalArgumentException("El registro está asociado al historial de préstamos.");
            }
        }
    }

    private static <T extends Comparable<? super T>> void añadir(ListaG<T> lista, T dato) {
        if (lista.Buscar(dato)) {
            throw new IllegalArgumentException("Ya existe un registro con esa clave.");
        }
        lista.Insertar(dato);
    }

    private static <T extends Comparable<? super T>> void modificar(ListaG<T> lista, T dato) {
        if (!lista.Modificar(dato)) {
            throw new IllegalArgumentException("No se encontró el registro a modificar.");
        }
    }

    private static <T> T buscar(Iterable<T> lista, ToIntFunction<T> clave, int codigo, String entidad) {
        for (T dato : lista) {
            int valor = clave.applyAsInt(dato);
            if (valor == codigo) {
                return dato;
            }
            if (valor > codigo) {
                break;
            }
        }
        throw new IllegalArgumentException("No se encontró el " + entidad + " " + codigo + ".");
    }
}
