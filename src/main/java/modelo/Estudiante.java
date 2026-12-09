package modelo;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Arrays;

public class Estudiante implements Comparable<Estudiante>, Serializable {
    private static final long serialVersionUID = 1L;
    private static final int AÑO_BASE = 1920;

    private record Carrera(String nombre, String facultad) {}

    // El índice de cada carrera es su código de 6 bits. Cada facultad ocupa un bloque consecutivo.
    private static final Carrera[] CARRERAS = crearCatalogo();

    private static Carrera[] crearCatalogo() {
        var catalogo = new java.util.ArrayList<Carrera>();
        agregarGrupo(catalogo, "Facultad de Ciencias Exactas y Tecnología (FCET)",
                "Ingeniería Civil",
                "Ingeniería Química",
                "Ingeniería de Alimentos",
                "Ingeniería Industrial",
                "Ingeniería Petrolera",
                "Ingeniería Electromecánica",
                "Ingeniería Ambiental",
                "Ingeniería en Control de Procesos");
        agregarGrupo(catalogo, "Facultad de Ingeniería en Ciencias de la Computación y Telecomunicaciones (FICCT)",
                "Ingeniería Informática",
                "Ingeniería en Sistemas",
                "Ingeniería en Redes y Telecomunicaciones",
                "Ingeniería en Robótica");
        agregarGrupo(catalogo, "Facultad de Ciencias Económicas y Empresariales (FCEE)",
                "Administración de Empresas",
                "Economía",
                "Ingeniería Comercial",
                "Ingeniería Financiera",
                "Comercio Internacional");
        agregarGrupo(catalogo, "Facultad de Ciencias Contables, Auditoría, Sistemas de Control de Gestión y Finanzas (FCCASCGF)",
                "Contaduría Pública",
                "Información y Control de Gestión");
        agregarGrupo(catalogo, "Facultad de Ciencias Jurídicas, Políticas, Sociales y Relaciones Internacionales (FCJPSRRII)",
                "Derecho",
                "Ciencia Política y Administración Pública",
                "Relaciones Internacionales",
                "Trabajo Social");
        agregarGrupo(catalogo, "Facultad de Humanidades (FH)",
                "Psicología",
                "Ciencias de la Comunicación",
                "Ciencias de la Educación",
                "Lenguas Modernas y Filología Hispánica",
                "Sociología",
                "Actividad Física",
                "Gestión del Turismo");
        agregarGrupo(catalogo, "Facultad de Ciencias de la Salud Humana (FCSH)",
                "Medicina",
                "Odontología",
                "Enfermería",
                "Nutrición y Dietética");
        agregarGrupo(catalogo, "Facultad de Ciencias Farmacéuticas y Bioquímicas (FCFB)",
                "Bioquímica",
                "Farmacia");
        agregarGrupo(catalogo, "Facultad de Ciencias del Hábitat, Diseño y Arte (FCHDA)",
                "Arquitectura",
                "Diseño Integral",
                "Planificación Territorial",
                "Arte");
        agregarGrupo(catalogo, "Facultad de Ciencias Agrícolas (FCA)",
                "Ingeniería Agronómica",
                "Ingeniería Forestal",
                "Biología",
                "Ciencias Ambientales");
        agregarGrupo(catalogo, "Facultad de Ciencias Veterinarias (FCV)",
                "Medicina Veterinaria y Zootecnia");
        agregarGrupo(catalogo, "Facultad Politécnica (FP)",
                "Ingeniería en Materiales",
                "Ingeniería Agrimensura",
                "Construcción Civil",
                "Electricidad Industrial",
                "Electrónica",
                "Mecánica General",
                "Mecánica Automotriz",
                "Ofimática");
        return catalogo.toArray(Carrera[]::new);
    }

    private static void agregarGrupo(java.util.List<Carrera> catalogo, String facultad, String... carreras) {
        for (String carrera : carreras) {
            catalogo.add(new Carrera(carrera, facultad));
        }
    }

    private int registro;
    private int ci;
    private String nombre;
    private int fecha; // día: 5 bits, mes: 4 bits, año desde 1920: 7 bits
    private int intcarrera;
    private char sexo;
    private int telefono;
    private String direccion;

    public Estudiante(int registro, int ci, String nombre, int dia, int mes, int año,
                      String carrera, char sexo, int telefono, String direccion) {
        setRegistro(registro);
        setCi(ci);
        setNombre(nombre);
        setFechaNacimiento(LocalDate.of(año, mes, dia));
        setCarrera(carrera);
        setSexo(sexo);
        setTelefono(telefono);
        setDireccion(direccion);
    }

    public static String[] carrerasDisponibles() {
        return Arrays.stream(CARRERAS).map(Carrera::nombre).toArray(String[]::new);
    }

    public static String facultadDe(String carrera) {
        return CARRERAS[codigoCarrera(carrera)].facultad();
    }

    private static int codigoCarrera(String carrera) {
        for (int codigo = 0; codigo < CARRERAS.length; codigo++) {
            if (CARRERAS[codigo].nombre().equals(carrera)) {
                return codigo;
            }
        }
        throw new IllegalArgumentException("Selecciona una carrera válida.");
    }

    private void setFechaNacimiento(LocalDate nacimiento) {
        int año = nacimiento.getYear() - AÑO_BASE;
        if (año < 0 || año > 127) {
            throw new IllegalArgumentException("El año de nacimiento debe estar entre 1920 y 2047.");
        }
        fecha = (nacimiento.getDayOfMonth() << 11) | (nacimiento.getMonthValue() << 7) | año;
    }

    public void setRegistro(int registro) { this.registro = registro; }
    public void setCi(int ci) { this.ci = ci; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setSexo(char sexo) { this.sexo = sexo; }
    public void setTelefono(int telefono) { this.telefono = telefono; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public void setCarrera(String carrera) { intcarrera = codigoCarrera(carrera); }
    public void setDia(int dia) { setFechaNacimiento(LocalDate.of(getAño() + AÑO_BASE, getMes(), dia)); }
    public void setMes(int mes) { setFechaNacimiento(LocalDate.of(getAño() + AÑO_BASE, mes, getDia())); }
    public void setAño(int año) { setFechaNacimiento(LocalDate.of(año, getMes(), getDia())); }

    public int getRegistro() { return registro; }
    public int getCi() { return ci; }
    public String getNombre() { return nombre; }
    public char getSexo() { return sexo; }
    public int getTelefono() { return telefono; }
    public String getDireccion() { return direccion; }
    public int getDia() { return fecha >>> 11; }
    public int getMes() { return (fecha >>> 7) & 15; }
    public int getAño() { return fecha & 127; }
    public LocalDate getFechaNacimiento() { return LocalDate.of(getAño() + AÑO_BASE, getMes(), getDia()); }
    public String getCarrera() { return CARRERAS[intcarrera].nombre(); }
    public String getFacultad() { return CARRERAS[intcarrera].facultad(); }

    @Override
    public int compareTo(Estudiante otro) {
        return Integer.compare(registro, otro.registro);
    }

    @Override
    public String toString() {
        return registro + ", " + ci + ", " + nombre + ", " + getFechaNacimiento()
                + ", " + getCarrera() + ", " + getFacultad()
                + ", " + sexo + ", " + telefono + ", " + direccion;
    }
}
