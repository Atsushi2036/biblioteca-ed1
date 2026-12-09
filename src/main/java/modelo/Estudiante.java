/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.io.Serializable;
/**
 *
 * @author DELL
 */
public class Estudiante implements Comparable,Serializable{
    int registro;
    int ci;
    String nombre;
    int fecha; // dia: 5 bits + mes: 4 bits + año: 7 bits = 16 bits
    int intcarrera; // 
    char sexo;
    int telefono;
    String direccion;
    
    public Estudiante(int registro,int ci,String nombre,int dia,int mes,int año,String carrera,char sexo,int telefono,String direccion){
        this.registro = registro;
        this.ci = ci;
        this.nombre = nombre;
        this.sexo = sexo;
        this.telefono = telefono;
        this.direccion = direccion;
        int mask = dia;
        mask = mask << 4;
        mask = mask | mes;
        mask = mask << 7;
        int naño = año - 1920;
        mask = mask | naño;
        fecha = mask;
        int numeroCarrera = -1;
        switch (carrera) {
        case "Ingeniería Civil":
            numeroCarrera = 0;
            break;
        case "Ingeniería Química":
            numeroCarrera = 1;
            break;
        case "Ingeniería de Alimentos":
            numeroCarrera = 2;
            break;
        case "Ingeniería Industrial":
            numeroCarrera = 3;
            break;
        case "Ingeniería Petrolera":
            numeroCarrera = 4;
            break;
        case "Ingeniería Electromecánica":
            numeroCarrera = 5;
            break;
        case "Ingeniería Ambiental":
            numeroCarrera = 6;
            break;
        case "Ingeniería en Control de Procesos":
            numeroCarrera = 7;
            break;
        case "Ingeniería en Materiales":
            numeroCarrera = 8;
            break;
        case "Ingeniería Agrimensura":
            numeroCarrera = 9;
            break;
        case "Ingeniería Informática":
            numeroCarrera = 10;
            break;
        case "Ingeniería en Sistemas":
            numeroCarrera = 11;
            break;
        case "Ingeniería en Redes y Telecomunicaciones":
            numeroCarrera = 12;
            break;
        case "Ingeniería en Robótica":
            numeroCarrera = 13;
            break;
        case "Administración de Empresas":
            numeroCarrera = 14;
            break;
        case "Economía":
            numeroCarrera = 15;
            break;
        case "Ingeniería Comercial":
            numeroCarrera = 16;
            break;
        case "Ingeniería Financiera":
            numeroCarrera = 17;
            break;
        case "Comercio Internacional":
            numeroCarrera = 18;
            break;
        case "Contaduría Pública":
            numeroCarrera = 19;
            break;
        case "Información y Control de Gestión":
            numeroCarrera = 20;
            break;
        case "Derecho":
            numeroCarrera = 21;
            break;
        case "Ciencia Política y Administración Pública":
            numeroCarrera = 22;
            break;
        case "Relaciones Internacionales":
            numeroCarrera = 23;
            break;
        case "Trabajo Social":
            numeroCarrera = 24;
            break;
        case "Psicología":
            numeroCarrera = 25;
            break;
        case "Ciencias de la Comunicación":
            numeroCarrera = 26;
            break;
        case "Ciencias de la Educación":
            numeroCarrera = 27;
            break;
        case "Lenguas Modernas y Filología Hispánica":
            numeroCarrera = 28;
            break;
        case "Sociología":
            numeroCarrera = 29;
            break;
        case "Actividad Física":
            numeroCarrera = 30;
            break;
        case "Gestión del Turismo":
            numeroCarrera = 31;
            break;
        case "Medicina":
            numeroCarrera = 32;
            break;
        case "Odontología":
            numeroCarrera = 33;
            break;
        case "Enfermería":
            numeroCarrera = 34;
            break;
        case "Nutrición y Dietética":
            numeroCarrera = 35;
            break;
        case "Bioquímica":
            numeroCarrera = 36;
            break;
        case "Farmacia":
            numeroCarrera = 37;
            break;
        case "Arquitectura":
            numeroCarrera = 38;
            break;
        case "Diseño Integral":
            numeroCarrera = 39;
            break;
        case "Planificación Territorial":
            numeroCarrera = 40;
            break;
        case "Arte":
            numeroCarrera = 41;
            break;
        case "Ingeniería Agronómica":
            numeroCarrera = 42;
            break;
        case "Ingeniería Forestal":
            numeroCarrera = 43;
            break;
        case "Biología":
            numeroCarrera = 44;
            break;
        case "Ciencias Ambientales":
            numeroCarrera = 45;
            break;
        case "Medicina Veterinaria y Zootecnia":
            numeroCarrera = 46;
            break;
        case "Construcción Civil":
            numeroCarrera = 47;
            break;
        case "Electricidad Industrial":
            numeroCarrera = 48;
            break;
        case "Electrónica":
            numeroCarrera = 49;
            break;
        case "Mecánica General":
            numeroCarrera = 50;
            break;
        case "Mecánica Automotriz":
            numeroCarrera = 51;
            break;
        case "Ofimática":
            numeroCarrera = 52;
            break;
        default:
            numeroCarrera = -1;
            break;
    }
        this.intcarrera = numeroCarrera;
    }    
    public void setRegistro(int registro){
        this.registro = registro;
    }
    
    public void setCi(int ci){
        this.ci = ci;
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public void setSexo(char sexo){
        this.sexo = sexo;
    }
    
     public void setTelefono(int telefono){
        this.telefono = telefono;
    }
    
    public void setDireccion(String direccion){
        this.direccion = direccion;
    }
    
    public void setDia(int dia){
    if (dia>= 1 && dia <=31) {
    int borrar = (int) Math.pow(2, 5)-1;
    borrar = borrar << 11;
    borrar = ~borrar;
    this.fecha = this.fecha & borrar;
    int mask = dia;
    mask = mask << 11;
    this.fecha = this.fecha | mask;                
    }
}

public void setMes(int mes){
    if (mes>= 1 && mes <=12) {
    int borrar = (int) Math.pow(2, 4)-1;
    borrar = borrar << 7;
    borrar = ~borrar;
    this.fecha = this.fecha & borrar;
    int mask = mes;
    mask = mask << 7;
    this.fecha = this.fecha | mask;                
    }
}

public void setAño(int año){
    if (año>= 1920 && año <=2026) {
    int borrar = (int) Math.pow(2, 7)-1;
    borrar = ~borrar;
    this.fecha = this.fecha & borrar;
    año = año - 1920;
    int mask = año;
    this.fecha = this.fecha | mask;                
    }
}
    
    public void setCarrera (String carrera){
        int numeroCarrera = -1;
        switch (carrera) {
        case "Ingeniería Civil":
            numeroCarrera = 0;
            break;
        case "Ingeniería Química":
            numeroCarrera = 1;
            break;
        case "Ingeniería de Alimentos":
            numeroCarrera = 2;
            break;
        case "Ingeniería Industrial":
            numeroCarrera = 3;
            break;
        case "Ingeniería Petrolera":
            numeroCarrera = 4;
            break;
        case "Ingeniería Electromecánica":
            numeroCarrera = 5;
            break;
        case "Ingeniería Ambiental":
            numeroCarrera = 6;
            break;
        case "Ingeniería en Control de Procesos":
            numeroCarrera = 7;
            break;
        case "Ingeniería en Materiales":
            numeroCarrera = 8;
            break;
        case "Ingeniería Agrimensura":
            numeroCarrera = 9;
            break;
        case "Ingeniería Informática":
            numeroCarrera = 10;
            break;
        case "Ingeniería en Sistemas":
            numeroCarrera = 11;
            break;
        case "Ingeniería en Redes y Telecomunicaciones":
            numeroCarrera = 12;
            break;
        case "Ingeniería en Robótica":
            numeroCarrera = 13;
            break;
        case "Administración de Empresas":
            numeroCarrera = 14;
            break;
        case "Economía":
            numeroCarrera = 15;
            break;
        case "Ingeniería Comercial":
            numeroCarrera = 16;
            break;
        case "Ingeniería Financiera":
            numeroCarrera = 17;
            break;
        case "Comercio Internacional":
            numeroCarrera = 18;
            break;
        case "Contaduría Pública":
            numeroCarrera = 19;
            break;
        case "Información y Control de Gestión":
            numeroCarrera = 20;
            break;
        case "Derecho":
            numeroCarrera = 21;
            break;
        case "Ciencia Política y Administración Pública":
            numeroCarrera = 22;
            break;
        case "Relaciones Internacionales":
            numeroCarrera = 23;
            break;
        case "Trabajo Social":
            numeroCarrera = 24;
            break;
        case "Psicología":
            numeroCarrera = 25;
            break;
        case "Ciencias de la Comunicación":
            numeroCarrera = 26;
            break;
        case "Ciencias de la Educación":
            numeroCarrera = 27;
            break;
        case "Lenguas Modernas y Filología Hispánica":
            numeroCarrera = 28;
            break;
        case "Sociología":
            numeroCarrera = 29;
            break;
        case "Actividad Física":
            numeroCarrera = 30;
            break;
        case "Gestión del Turismo":
            numeroCarrera = 31;
            break;
        case "Medicina":
            numeroCarrera = 32;
            break;
        case "Odontología":
            numeroCarrera = 33;
            break;
        case "Enfermería":
            numeroCarrera = 34;
            break;
        case "Nutrición y Dietética":
            numeroCarrera = 35;
            break;
        case "Bioquímica":
            numeroCarrera = 36;
            break;
        case "Farmacia":
            numeroCarrera = 37;
            break;
        case "Arquitectura":
            numeroCarrera = 38;
            break;
        case "Diseño Integral":
            numeroCarrera = 39;
            break;
        case "Planificación Territorial":
            numeroCarrera = 40;
            break;
        case "Arte":
            numeroCarrera = 41;
            break;
        case "Ingeniería Agronómica":
            numeroCarrera = 42;
            break;
        case "Ingeniería Forestal":
            numeroCarrera = 43;
            break;
        case "Biología":
            numeroCarrera = 44;
            break;
        case "Ciencias Ambientales":
            numeroCarrera = 45;
            break;
        case "Medicina Veterinaria y Zootecnia":
            numeroCarrera = 46;
            break;
        case "Construcción Civil":
            numeroCarrera = 47;
            break;
        case "Electricidad Industrial":
            numeroCarrera = 48;
            break;
        case "Electrónica":
            numeroCarrera = 49;
            break;
        case "Mecánica General":
            numeroCarrera = 50;
            break;
        case "Mecánica Automotriz":
            numeroCarrera = 51;
            break;
        case "Ofimática":
            numeroCarrera = 52;
            break;
        default:
            numeroCarrera = -1;
            break;
    }
        this.intcarrera = numeroCarrera;
    }
    
    public int getRegistro(){
    return this.registro;
    }
    
    public int getCi(){
    return this.ci;
    }
    
    public String getNombre(){
        return this.nombre;
    }
    
    public int getDia(){
        return this.fecha >>> 11;  
    }
    
    public int getMes(){
        int mes = this.fecha >>> 7;
        mes = mes << 28;
        mes = mes >>> 28;
        return mes;
    }
    public int getAño(){
        int año = this.fecha;
        año = año << 25;
        año = año >>> 25;
        return año;
    }
    public String getCarrera(){
        String carrera = "";
        //hacer con ia
        return carrera;
    }
    
    public String getFacultad(){
        switch (this.intcarrera) {
        case 0:
            return "Ingeniería Civil";
        case 1:
            return "Ingeniería Química";
        case 2:
            return "Ingeniería de Alimentos";
        case 3:
            return "Ingeniería Industrial";
        case 4:
            return "Ingeniería Petrolera";
        case 5:
            return "Ingeniería Electromecánica";
        case 6:
            return "Ingeniería Ambiental";
        case 7:
            return "Ingeniería en Control de Procesos";
        case 8:
            return "Ingeniería en Materiales";
        case 9:
            return "Ingeniería Agrimensura";
        case 10:
            return "Ingeniería Informática";
        case 11:
            return "Ingeniería en Sistemas";
        case 12:
            return "Ingeniería en Redes y Telecomunicaciones";
        case 13:
            return "Ingeniería en Robótica";
        case 14:
            return "Administración de Empresas";
        case 15:
            return "Economía";
        case 16:
            return "Ingeniería Comercial";
        case 17:
            return "Ingeniería Financiera";
        case 18:
            return "Comercio Internacional";
        case 19:
            return "Contaduría Pública";
        case 20:
            return "Información y Control de Gestión";
        case 21:
            return "Derecho";
        case 22:
            return "Ciencia Política y Administración Pública";
        case 23:
            return "Relaciones Internacionales";
        case 24:
            return "Trabajo Social";
        case 25:
            return "Psicología";
        case 26:
            return "Ciencias de la Comunicación";
        case 27:
            return "Ciencias de la Educación";
        case 28:
            return "Lenguas Modernas y Filología Hispánica";
        case 29:
            return "Sociología";
        case 30:
            return "Actividad Física";
        case 31:
            return "Gestión del Turismo";
        case 32:
            return "Medicina";
        case 33:
            return "Odontología";
        case 34:
            return "Enfermería";
        case 35:
            return "Nutrición y Dietética";
        case 36:
            return "Bioquímica";
        case 37:
            return "Farmacia";
        case 38:
            return "Arquitectura";
        case 39:
            return "Diseño Integral";
        case 40:
            return "Planificación Territorial";
        case 41:
            return "Arte";
        case 42:
            return "Ingeniería Agronómica";
        case 43:
            return "Ingeniería Forestal";
        case 44:
            return "Biología";
        case 45:
            return "Ciencias Ambientales";
        case 46:
            return "Medicina Veterinaria y Zootecnia";
        case 47:
            return "Construcción Civil";
        case 48:
            return "Electricidad Industrial";
        case 49:
            return "Electrónica";
        case 50:
            return "Mecánica General";
        case 51:
            return "Mecánica Automotriz";
        case 52:
            return "Ofimática";
        default:
            return "";
    }
    }
    
    @Override
    public int compareTo(Object o){
        Estudiante E = (Estudiante) o;
        return ((getRegistro()<E.getRegistro())?-1:(getRegistro()>E.getRegistro())?1:0);
    }
    
    
@Override
public String toString(){
    return registro + ", " + ci + ", " + nombre
         + ", " + getDia() + "/" + getMes() + "/" + (getAño() + 1920)
         + ", " + getFacultad()
         + ", " + sexo + ", " + telefono + ", " + direccion;
}
}
