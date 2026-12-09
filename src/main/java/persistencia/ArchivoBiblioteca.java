package persistencia;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalTime;
import modelo.Estudiante;
import modelo.Libro;
import modelo.Prestatario;
import modelo.Transaccion;
import negocio.Biblioteca;

public final class ArchivoBiblioteca {
    private static final String FORMATO = "Biblioteca ED1";
    private static final int VERSION = 1;
    private static final int MAX_REGISTROS = 100_000;

    private ArchivoBiblioteca() {}

    public static void guardar(Path destino, Biblioteca biblioteca) throws IOException {
        Path archivo = destino.toAbsolutePath().normalize();
        Path temporal = Files.createTempFile(archivo.getParent(), ".biblioteca-", ".tmp");
        try {
            try (var salida = new DataOutputStream(new BufferedOutputStream(Files.newOutputStream(temporal)))) {
                salida.writeUTF(FORMATO);
                salida.writeInt(VERSION);
                escribirLista(salida, biblioteca.libros(), ArchivoBiblioteca::escribirLibro);
                escribirLista(salida, biblioteca.estudiantes(), ArchivoBiblioteca::escribirEstudiante);
                escribirLista(salida, biblioteca.prestatarios(), ArchivoBiblioteca::escribirPrestatario);
                escribirLista(salida, biblioteca.transacciones(), ArchivoBiblioteca::escribirTransaccion);
            }
            try {
                Files.move(temporal, archivo, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException ex) {
                Files.move(temporal, archivo, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temporal);
        }
    }

    public static Biblioteca abrir(Path archivo) throws IOException {
        try (var entrada = new DataInputStream(new BufferedInputStream(Files.newInputStream(archivo)))) {
            if (!FORMATO.equals(entrada.readUTF()) || entrada.readInt() != VERSION) {
                throw new IOException("El archivo no es un archivo de biblioteca compatible.");
            }
            Biblioteca biblioteca = new Biblioteca();
            for (int i = cantidad(entrada); i > 0; i--) {
                biblioteca.añadirLibro(new Libro(entrada.readInt(), entrada.readUTF(), entrada.readUTF(),
                        entrada.readInt(), entrada.readInt(), entrada.readInt(), entrada.readInt(),
                        entrada.readUTF(), entrada.readUTF(), entrada.readUTF()));
            }
            for (int i = cantidad(entrada); i > 0; i--) {
                int registro = entrada.readInt();
                int ci = entrada.readInt();
                String nombre = entrada.readUTF();
                LocalDate fecha = LocalDate.ofEpochDay(entrada.readLong());
                biblioteca.añadirEstudiante(new Estudiante(registro, ci, nombre, fecha.getDayOfMonth(),
                        fecha.getMonthValue(), fecha.getYear(), entrada.readUTF(), entrada.readChar(),
                        entrada.readInt(), entrada.readUTF()));
            }
            for (int i = cantidad(entrada); i > 0; i--) {
                int codigo = entrada.readInt();
                String nombre = entrada.readUTF();
                int ci = entrada.readInt();
                LocalDate fecha = LocalDate.ofEpochDay(entrada.readLong());
                biblioteca.añadirPrestatario(new Prestatario(codigo, nombre, ci, fecha.getDayOfMonth(),
                        fecha.getMonthValue(), fecha.getYear(), entrada.readChar(), entrada.readInt()));
            }
            for (int i = cantidad(entrada); i > 0; i--) {
                int codigoLibro = entrada.readInt();
                int registro = entrada.readInt();
                int codigoPrestatario = entrada.readInt();
                LocalDate fecha = LocalDate.ofEpochDay(entrada.readLong());
                LocalDate vencimiento = LocalDate.ofEpochDay(entrada.readLong());
                LocalTime hora = LocalTime.ofSecondOfDay(entrada.readInt());
                String observacion = entrada.readUTF();
                LocalDate devolucion = entrada.readBoolean() ? LocalDate.ofEpochDay(entrada.readLong()) : null;
                biblioteca.registrarTransaccion(codigoLibro, registro, codigoPrestatario, fecha,
                        vencimiento, hora, observacion, devolucion);
            }
            if (entrada.read() != -1) {
                throw new IOException("El archivo contiene datos adicionales inesperados.");
            }
            return biblioteca;
        } catch (IllegalArgumentException | DateTimeException ex) {
            throw new IOException("El archivo contiene un registro inválido: " + ex.getMessage(), ex);
        }
    }

    private static int cantidad(DataInputStream entrada) throws IOException {
        int cantidad = entrada.readInt();
        if (cantidad < 0 || cantidad > MAX_REGISTROS) {
            throw new IOException("Cantidad de registros inválida.");
        }
        return cantidad;
    }

    @FunctionalInterface
    private interface Escritura<T> {
        void escribir(DataOutputStream salida, T dato) throws IOException;
    }

    private static <T> void escribirLista(DataOutputStream salida, Iterable<T> lista, Escritura<T> escritura)
            throws IOException {
        int cantidad = 0;
        for (T dato : lista) {
            if (++cantidad > MAX_REGISTROS) {
                throw new IOException("La lista supera el máximo de registros.");
            }
        }
        salida.writeInt(cantidad);
        for (T dato : lista) {
            escritura.escribir(salida, dato);
        }
    }

    private static void escribirLibro(DataOutputStream salida, Libro libro) throws IOException {
        salida.writeInt(libro.getCodigo());
        salida.writeUTF(libro.getTitulo());
        salida.writeUTF(libro.getAutor());
        salida.writeInt(libro.getEdiciones());
        salida.writeInt(libro.getPaginas());
        salida.writeInt(libro.getTomos());
        salida.writeInt(libro.getAño());
        salida.writeUTF(libro.getEstado());
        salida.writeUTF(libro.getEditorial());
        salida.writeUTF(libro.getObservacion());
    }

    private static void escribirEstudiante(DataOutputStream salida, Estudiante estudiante) throws IOException {
        salida.writeInt(estudiante.getRegistro());
        salida.writeInt(estudiante.getCi());
        salida.writeUTF(estudiante.getNombre());
        salida.writeLong(estudiante.getFechaNacimiento().toEpochDay());
        salida.writeUTF(estudiante.getCarrera());
        salida.writeChar(estudiante.getSexo());
        salida.writeInt(estudiante.getTelefono());
        salida.writeUTF(estudiante.getDireccion());
    }

    private static void escribirPrestatario(DataOutputStream salida, Prestatario prestatario) throws IOException {
        salida.writeInt(prestatario.getcod());
        salida.writeUTF(prestatario.getNom());
        salida.writeInt(prestatario.getci());
        salida.writeLong(prestatario.getFechaNacimiento().toEpochDay());
        salida.writeChar(prestatario.getsexo());
        salida.writeInt(prestatario.gettelefono());
    }

    private static void escribirTransaccion(DataOutputStream salida, Transaccion transaccion) throws IOException {
        salida.writeInt(transaccion.getCodLibro());
        salida.writeInt(transaccion.getRegEst());
        salida.writeInt(transaccion.getCodPrestatario());
        salida.writeLong(transaccion.getFechaPrestamo().toEpochDay());
        salida.writeLong(transaccion.getVencimiento().toEpochDay());
        salida.writeInt(transaccion.getHoraPrestamo().toSecondOfDay());
        salida.writeUTF(transaccion.getObservacion());
        salida.writeBoolean(transaccion.estaDevuelto());
        if (transaccion.estaDevuelto()) {
            salida.writeLong(transaccion.getFechaDevolucion().toEpochDay());
        }
    }
}
