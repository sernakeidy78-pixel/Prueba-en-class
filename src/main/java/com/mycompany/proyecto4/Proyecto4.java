/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyecto4;

import javax.swing.JOptionPane;

/**
 *
 * @author B17-1-0207-001
 */
public class Proyecto4 {

    public static void main(String[] args) {
        
    
        //Asignar variables
          int a,b,c,d,e;
          
         //Asiganar el valor a las variables 
         
       
     a = Integer.parseInt(JOptionPane.showInputDialog(null, "ingrese el valor de a"));
     b = Integer.parseInt(JOptionPane.showInputDialog(null, "ingrese el valor de b"));
     c = Integer.parseInt(JOptionPane.showInputDialog(null, "ingrese el valor de c"));
     d = Integer.parseInt(JOptionPane.showInputDialog(null, "ingrese el valor de d"));
     e = Integer.parseInt(JOptionPane.showInputDialog(null,"ingrese el valor de e"));
     
     
     
     
     boolean condition = true;
System.out.println("Valor de a inicial = "+ a);

 // operador de pre-incremento
 // a = a+1 y entonces c = a;
 c = ++a;
System.out.println("Valor de c preincremento(++a) = " + c);

 // operador de post-incremento
 // c=b entonces b=b+1 (b pasa a ser 11)
 c = b++;
 System.out.println("Valor de c postincremento(b++) = " + c);
 
 // operador de pre-decremento
 // d=d-1 entonces c=d
 c = --d;
System.out.println("Valor de c predecremento (--d) = " + c);

 // operador de post-decremento
 // c=e entonces e=e-1 (e pasa aser 39)
 c = e--;
System.out.println("Valor de c postdecremento(e--) = " + c);
 // Operador lógico not
 
System.out.println("Valor de !condition =" + !condition);

JOptionPane.showMessageDialog(null," el valor de  a es:" + e); 
JOptionPane.showMessageDialog(null," el valor de  a es:" + e); 

//Fundamentos 
    }
    
}








           
           
           
         
         
          


          

           

          

          
          
          
         




     
         
              
         
         

