package modelo;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

public class Transaccion implements Comparable<Transaccion>, Serializable {
    private static final long serialVersionUID = 1L;

    private final int id;
    private final int codlibro;
    private final int registroest;
    private final int codpresta;
    private final int fechaprestamo;
    private final int vencimiento;
    private final int horaprestamo;
    private final String observacion;
    private int fechadevolucion; // 0 mientras el préstamo siga abierto

    public Transaccion(Estudiante estudiante, Libro libro, Prestatario prestatario, int id,
                       LocalDate prestamo, LocalDate vencimiento, LocalTime hora, String observacion) {
        if (id < 1 || vencimiento.isBefore(prestamo)) {
            throw new IllegalArgumentException("El vencimiento no puede ser anterior al préstamo y el ID debe ser positivo.");
        }
        this.id = id;
        codlibro = libro.getCodigo();
        registroest = estudiante.getRegistro();
        codpresta = prestatario.getcod();
        fechaprestamo = empaquetarFecha(prestamo);
        this.vencimiento = empaquetarFecha(vencimiento);
        horaprestamo = (hora.getHour() << 6) | hora.getMinute();
        this.observacion = Objects.requireNonNullElse(observacion, "").strip();
    }

    public void devolver(LocalDate fecha) {
        if (estaDevuelto()) {
            throw new IllegalArgumentException("Este préstamo ya fue devuelto.");
        }
        if (fecha.isBefore(getFechaPrestamo())) {
            throw new IllegalArgumentException("La devolución no puede ser anterior al préstamo.");
        }
        fechadevolucion = empaquetarFecha(fecha);
    }

    // Día: 5 bits. Mes: 4 bits. Año completo en los bits restantes.
    private static int empaquetarFecha(LocalDate fecha) {
        if (fecha.getYear() < 1 || fecha.getYear() > 9999) {
            throw new IllegalArgumentException("El año debe estar entre 1 y 9999.");
        }
        return (fecha.getYear() << 9) | (fecha.getMonthValue() << 5) | fecha.getDayOfMonth();
    }

    private static LocalDate leerFecha(int fecha) {
        return LocalDate.of(fecha >>> 9, (fecha >>> 5) & 15, fecha & 31);
    }

    public int getId() { return id; }
    public int getCodLibro() { return codlibro; }
    public int getRegEst() { return registroest; }
    public int getCodPrestatario() { return codpresta; }
    public LocalDate getFechaPrestamo() { return leerFecha(fechaprestamo); }
    public LocalDate getVencimiento() { return leerFecha(vencimiento); }
    public LocalDate getFechaDevolucion() { return estaDevuelto() ? leerFecha(fechadevolucion) : null; }
    public LocalTime getHoraPrestamo() { return LocalTime.of(horaprestamo >>> 6, horaprestamo & 63); }
    public String getObservacion() { return observacion; }
    public boolean estaDevuelto() { return fechadevolucion != 0; }

    @Override
    public int compareTo(Transaccion otra) {
        return Integer.compare(id, otra.id);
    }

    @Override
    public String toString() {
        String estado = estaDevuelto() ? "devuelto el " + getFechaDevolucion() : "pendiente";
        return "#" + id + " | Libro " + codlibro + " | Estudiante " + registroest
                + " | Encargado " + codpresta + " | " + getFechaPrestamo() + " " + getHoraPrestamo()
                + " | Vence " + getVencimiento() + " | " + estado
                + (observacion.isEmpty() ? "" : " | " + observacion);
    }
}
