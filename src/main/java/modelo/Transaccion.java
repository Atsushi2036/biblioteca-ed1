/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import modelo.*;
import java.io.Serializable;
/**
 *
 * @author DELL
 */
public class Transaccion implements Comparable,Serializable{
    int id;
    int codlibro;
    int registroest;
    int codpresta;
    int fechaprestamo;
    int fechadevolucion;
    String observacion;
    int horaprestamo;
    
    public Transaccion(Estudiante E,Libro L, Prestatario P,int id,int dia,int mes,int año,int diad,int mesd,String obs,int hora,int min){
        if ((año > 25)&&(año<28)){
            this.id = id;
            this.codlibro = L.codigo;
            this.registroest = E.registro;
            this.codpresta = P.codigo;
            int mask = dia;
            int mask1= diad;
            mask = mask << 4;
            mask = mask | mes;
            mask = mask << 1;
            
            mask1 = diad;
            mask1 = mask1 << 4;
            mask1= mask1 | mesd;
            mask1 = mask1 << 1;
            if (año == 26){
                mask = mask | 0;
                mask1 = mask1 | 0;
            } else {
                mask = mask | 1;
                mask1 = mask1| 1;
            }
            this.fechaprestamo = mask;
            this.fechadevolucion = mask1;
            this.observacion = obs;
            mask = hora;
            mask = mask << 6;
            mask = mask | min;
            this.horaprestamo = mask;
        }
    }
    
    public void setId(int id){
        this.id = id;
    }
    
    public void setCodLibro(Libro L){
        this.codlibro = L.codigo;
    }
    
    public void setRegistroEst(Estudiante E){
        this.registroest = E.registro;
    }
    
    public void setCodPrestatario(Prestatario P){
        this.codpresta = P.codigo;
    }
    //setters Fecha Prestamo
    public void setDiaP(int dia){
        int borrar = (int) Math.pow(2,5)-1;
        borrar = borrar << 5;
        borrar = ~borrar;
        this.fechaprestamo = this.fechaprestamo & borrar;
        int mask = dia;
        mask = mask << 5;
        this.fechaprestamo = this.fechaprestamo | mask;
    }
    
    public void setMesP(int mes){
        int borrar = (int) Math.pow(2,4)-1;
        borrar = borrar << 1;
        borrar = ~borrar;
        this.fechaprestamo = this.fechaprestamo & borrar;
        int mask = mes;
        mask = mask << 1;
        this.fechaprestamo = this.fechaprestamo | mask;
    }
    //setters Fecha Devolucion
    public void setDiaD(int dia){
        int borrar = (int) Math.pow(2,5)-1;
        borrar = borrar << 5;
        borrar = ~borrar;
        this.fechaprestamo = this.fechaprestamo & borrar;
        int mask = dia;
        mask = mask << 5;
        this.fechaprestamo = this.fechaprestamo | mask;
    }
    
    public void setMesD(int mes){
        int borrar = (int) Math.pow(2,4)-1;
        borrar = borrar << 1;
        borrar = ~borrar;
        this.fechaprestamo = this.fechaprestamo & borrar;
        int mask = mes;
        mask = mask << 1;
        this.fechaprestamo = this.fechaprestamo | mask;
    }
    public void setObs(String obs){
        this.observacion = obs;
    }
    
    public void setHora(int hora){
        int borrar = (int) Math.pow(2,5)-1;
        borrar = borrar << 6;
        borrar = ~borrar;
        this.horaprestamo = this.horaprestamo & borrar;
        int mask = hora;
        mask = mask << 6;
        this.horaprestamo = this.horaprestamo | mask;
    }
    
    public void setMin(int min){
        int borrar = (int) Math.pow(2,6)-1;
        borrar = ~borrar;
        this.horaprestamo = this.horaprestamo & borrar;
        int mask = min;
        this.horaprestamo = this.horaprestamo | mask;
    }
    //public void setAño()
    
    public int getId(){
        return this.id;
    }
    
    public int getCodLibro(){
        return this.codlibro;
    }
    
    public int getRegEst(){
        return this.registroest;
    }
    
    public int getCodPrestatario(){
        return this.codpresta;
    }
    
    public int getDiaP(){
        return this.fechaprestamo>>5;  
    }
    
    public int getMesP(){
        int dato = this.fechaprestamo;
        int mask = (int) Math.pow(2,4)-1;
        dato = dato >> 1;
        dato = dato & mask;
        return dato;
    }
    public int getDiaD(){
        return this.fechadevolucion>>5;  
    }
    
    public int getMesD(){
        int dato = this.fechadevolucion;
        int mask = (int) Math.pow(2,4)-1;
        dato = dato >> 1;
        dato = dato & mask;
        return dato;
    }
    
    public int getAño(){
        int dato = this.fechadevolucion;
        int mask = (int) Math.pow(2,1)-1;
        dato = dato & mask;
        return dato;
    }
    
    public String getObservacion(){
        return this.observacion;
    }
    
    public int getHora(){
        int dato = this.horaprestamo;
        int mask = (int) Math.pow(2,5)-1;
        dato = dato >> 6;
        dato = dato & mask;
        return dato;
    }
    
    public int getMing(){
        int dato = this.horaprestamo;
        int mask = (int) Math.pow(2,6)-1;
        dato = dato & mask;
        return dato;
    }
    
    @Override
    public int compareTo(Object o){
        Transaccion T = (Transaccion) o;
        return ((getId()<T.getId())?-1:(getId()>T.getId())?1:0);
    }
    
 @Override
public String toString(){
    int anio = 2026 + getAño();
    return id + ", " + codlibro + ", " + registroest
         + ", " + codpresta
         + ", " + getDiaP() + "/" + getMesP() + "/" + anio
         + ", " + getDiaD() + "/" + getMesD() + "/" + anio
         + ", " + String.format("%02d:%02d", getHora(), getMing())
         + ", " + observacion;
}
}
