/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package negocio;
import java.io.Serializable; 
/**
 *
 * @author HP Pavilion
 */
public class NodoGP <Tipovar> implements
Serializable
{ Tipovar Dato;
NodoGP<Tipovar> Enlace;
public NodoGP(){
Enlace=null;
}
public NodoGP (Tipovar Dato){
this.Dato=Dato;
Enlace=null;
}
public void SetDato(Tipovar Dato){
this.Dato=Dato;
}

public Tipovar GetDato(){
return Dato;
}
public void SetEnlace(NodoGP<Tipovar> P){
Enlace=P;
}
public NodoGP<Tipovar> GetEnlace(){
return Enlace;
}
@Override
public String toString() {
return "NodoGP{" + "Dato=" + Dato + ", Enlace="
+ Enlace + '}';
}
}

