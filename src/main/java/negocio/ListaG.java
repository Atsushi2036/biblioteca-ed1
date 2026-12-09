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
public class ListaG<Tipovar extends Comparable>
implements Serializable{ NodoGP<Tipovar> L;
int Cant;
public ListaG(){
L=null;
Cant=0; }
public int cantidad(){
return Cant;
}
public void Insertar(Tipovar Dato){
if (L==null) { //esta vacia
NodoGP P=new NodoGP<Tipovar>();
P.SetDato(Dato);
L=P;
Cant++;
}else {
NodoGP<Tipovar> Ant = null;
NodoGP<Tipovar> Aux = L;
while
((Aux!=null)&&(Aux.GetDato().compareTo(Dato)<=0
)) {
Ant=Aux;
Aux=Aux.GetEnlace();
}
NodoGP P= new NodoGP<Tipovar>(Dato);
if (Ant==null) {//inserta en el primero
P.SetEnlace(L);
L=P;
Cant++;
}else {
if (Ant.GetDato().compareTo(Dato)!=0) {
Ant.SetEnlace(P);
P.SetEnlace(Aux);
Cant++;
}
}
}
}
public String Mostrar(){
String S="Vacia !!!";
if (L!=null) {
S="";
NodoGP P=L;
while (P!=null) {
if (P.GetEnlace()==null) S=S+P.GetDato();
else S=S+P.GetDato()+"->";
P=P.GetEnlace();
}
}
return S;
}

public Boolean Buscar(Tipovar Dato){
if (L==null) {
return (false);
} else {
NodoGP<Tipovar> Aux = L;
while
((Aux!=null)&&(Aux.GetDato().compareTo(Dato)!=0))
Aux=Aux.GetEnlace();
if (Aux!=null)
return true;
else return false;
}
}
public Tipovar Getdato(int pos){
NodoGP<Tipovar> Aux=L;
for (int i = 1; i <pos; i++) {
Aux=Aux.GetEnlace();
}
return(Aux.GetDato());
}
public Tipovar BuscarObj(Tipovar Dato){
if (L==null) {
return Dato;
} else {
NodoGP<Tipovar> Aux = L;
while
((Aux!=null)&&(Aux.GetDato().compareTo(Dato)!=0)
)
Aux=Aux.GetEnlace();
if (Aux!=null)
Dato=Aux.GetDato();
return Dato;
} }
public boolean Modificar(Tipovar Dato){
if (L==null) {
return false;
} else {
NodoGP<Tipovar> Aux = L;
while
((Aux!=null)&&(Aux.GetDato().compareTo(Dato)!=0))
Aux=Aux.GetEnlace();
if (Aux!=null) {
Aux.Dato=Dato;
return true;
}
return false;
}
}
public void Eliminar(Tipovar ele){
if (L!=null){
NodoGP<Tipovar> Aux=L;
NodoGP<Tipovar> Ant=null;
while
((Aux!=null)&&(Aux.GetDato().compareTo(ele)!=0)){
Ant=Aux;
Aux=Aux.GetEnlace(); }
if (Aux!=null)
if (Ant==null){
L=L.GetEnlace();
Cant--; }
else{ Ant.SetEnlace(Aux.GetEnlace());
Cant--;
} } }
@Override
/*public String toString() {
String S=" ";
NodoGP<Tipovar> Aux=L;
while (Aux!=null)
{ S=S+Aux.toString()+'\n';
Aux=Aux.GetEnlace(); }
return S;
} */


public String toString() {
    String S = "";
    NodoGP<Tipovar> Aux = L;
    while (Aux != null) {
        S = S + Aux.GetDato().toString() + '\n';
        Aux = Aux.GetEnlace();
    }
    return S;
}
}
