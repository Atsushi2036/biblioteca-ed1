/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import negocio.ListaG;
/**
 *
 * @author atsus
 */
public class ArchivoLista<T extends Comparable<? super T> & Serializable>{
    private final File archivo;
    
    public ArchivoLista(String rutaArchivo){
        this.archivo = new File(rutaArchivo);
    }
    
    public void guardar(ListaG<T> lista) throws IOException{
        try (ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(archivo))){
            salida.writeObject(lista);
        }
    }
    
    @SuppressWarnings("unchecked")
    public ListaG<T> cargar() throws IOException, ClassNotFoundException{
        if (!archivo.exists()){
            return new ListaG<>();
        }
        
        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(archivo))){
            Object contenido = entrada.readObject();
            
            if(!(contenido instanceof ListaG<?>)){
                throw new IOException("El archivo no contiene una ListaG");
            }
            
            return (ListaG<T>) contenido;
        }
    } 
}
