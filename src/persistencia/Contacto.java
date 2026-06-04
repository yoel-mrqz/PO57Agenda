
package persistencia;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Contacto {
    private String DNI;
    private String nombre;
    private String apellidos;
    private String direccion;
    private String telefono;
    private Date fechnac;
    
    
 


   //Constructor
    public Contacto(int indi, String DNI, String nombre, String apellidos, String direccion, String telefono, String par) {
        this.DNI = DNI;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.direccion = direccion;
        this.telefono = telefono ;
        this.fechnac = fechnac;
    }
//Getters & Setters
    
    public String getDNI() {
        return DNI;
    }

    public void setDNI(String DNI) {
        this.DNI = DNI;
    }
    
    public String getnombre() {
        return nombre;
    }

    public void setnombre(String nombre) {
        this.nombre = nombre;
    }

    public String getapellidos() {
        return apellidos;
    }

    public void setapellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    

    public String getdireccion() {
        return direccion;
    }

    public void setProvincia(String direccion) {
        this.direccion = direccion;
    }
    
    public String gettelefono() {
        return telefono;
    }

    public void settelefono(String telefono) {
        this.telefono = telefono;
    }
    public Date getfechnac() {
        return fechnac;
    }

    public void setfechnac(Date fechnac) {
        this.fechnac = fechnac;
    }
   public String[] toArrayString(){

       SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy"); //Formato en el que se debe escribir la fecha.
       
       String[] col = new String[4];
       col[0] = DNI;
       col[1] = nombre;
       col[2] = apellidos;
       col[3] = direccion;
       col[4] = telefono;
       col[5] = sdf.format(fechnac);
       
       return col;
   }
}

