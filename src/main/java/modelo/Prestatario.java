/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.io.Serializable;
import java.time.LocalDate;
/**
 *
 * @author DELL
 */
public class Prestatario implements Comparable<Prestatario>, Serializable {
    int codigo;
    String Nombre;
    int ci;
    int fecha;  // dia: 5 bits + mes: 4 bits + año: 7 bits = 16 bits
    char sexo;
    int telefono;
    
    public Prestatario(int cod,String Nombre,int ci,int dia,int mes,int año,char sex,int tele){
        this.codigo = cod;
        this.Nombre = Nombre;
        this.ci = ci;
        setFechaNacimiento(LocalDate.of(año, mes, dia));
        this.sexo = sex;
        this.telefono = tele;
    }
    
    //Setters
    
    public void Setcog(int cod){
        this.codigo = cod;
    }
    
    public void setnombre(String nom){
        this.Nombre=nom;
    }
    
    public void setci(int Ci){
        this.ci=Ci;
    }
    
    public void setsexo(char sexo){
        this.sexo=sexo;
        
    }
    
    public void settel(int tele){
        this.telefono=tele;
    }
    
    public void SetDia(int dia){
        setFechaNacimiento(LocalDate.of(getAño() + 1920, getMes(), dia));
    }
    
    public void SetMes(int mes){
        setFechaNacimiento(LocalDate.of(getAño() + 1920, mes, getDia()));
    }
    
    public void SetAño(int año){
        setFechaNacimiento(LocalDate.of(año, getMes(), getDia()));
    }

    private void setFechaNacimiento(LocalDate nacimiento) {
        int año = nacimiento.getYear() - 1920;
        if (año < 0 || año > 127) {
            throw new IllegalArgumentException("El año de nacimiento debe estar entre 1920 y 2047.");
        }
        fecha = (nacimiento.getDayOfMonth() << 11) | (nacimiento.getMonthValue() << 7) | año;
    }

    public LocalDate getFechaNacimiento() {
        return LocalDate.of(getAño() + 1920, getMes(), getDia());
    }
    
    //Getters
    
    public int getcod(){
        return codigo;
    }
    
    public String getNom(){
        return Nombre;
    }
    
    public int getci(){
        return ci;
    }
    
    public char getsexo(){
        return sexo;
    }
    
    public int gettelefono(){
        return telefono;
    }
    
    public int getDia(){
        return this.fecha >> 11;  
    }
    
    public int getMes(){
        int mes = this.fecha >> 7; //32-4
        mes = mes << 28;
        mes = mes >>>28;
        return mes;
    }
    public int getAño(){
        int año = this.fecha; //32-7
        año = año << 25;
        año = año >>>25;
        return año;
    }
    
    @Override
    public int compareTo(Prestatario otro){
        return Integer.compare(codigo, otro.codigo);
    }
    
    @Override
public String toString(){
    return codigo + ", " + Nombre + ", " + ci
         + ", " + getDia() + "/" + getMes() + "/" + (getAño() + 1920)
         + ", " + sexo + ", " + telefono;
}
}
