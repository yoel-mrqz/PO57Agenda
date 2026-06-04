 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

import agenda.Agenda;
import po57agenda.Agenda;
import java.util.ArrayList;
import java.util.Date;
import persistencia.Contacto;


/**
 *
 * @author yoeld
 */
public class Main {
private static ArrayList<Contacto> listaContactos = new ArrayList<>();

    public static void aniadirContacto(Contacto contacto) {
    
        
        ListaContactos.add(contacto);
        System.out.println();
    }
    
    
    
    
    
    
    
    
    public static void main(String[] args) {
        Agenda agenda = new Agenda();
        agenda.setVisible(true);
        agenda.setLocationRelativeTo(null);
        //permite centrar la interfaz
    }



//Array
  /* public String[] toArrayString(){

       SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
       
       String[] col = new String[4];
       col[0] = nombre;
       col[1] = apellidos;
      // col[2] = fechaAlta.toString();
      col[2] = sdf.format(fechaAlta);
       col[3] = provincia;
       return col;
   }*/
}

