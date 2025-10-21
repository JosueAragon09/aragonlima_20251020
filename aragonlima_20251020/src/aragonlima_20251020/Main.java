/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aragonlima_20251020;

/**
 *
 * @author UFG
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Pila miPila = new Pila(5);
        
        System.out.println("¿La pila esta vacia?" + miPila.estaVacia());//DEVOLVERA TRUE O FALSE
        System.out.println();
        
        System.out.println("AGREGANDO VALORES CON METODO PUSH()");
        miPila.push(10);//AGREGANDO VALOR ENTERO NUMERO 10
        miPila.push(20);
        miPila.push(30);
        miPila.push(40);
        miPila.push(50);
        
        System.out.println();
        
        miPila.mostrar();
        System.out.println("Tamaño actual de la pila " + miPila.tamano());
        System.out.println();
        
        
        System.out.println("AGREGAR ELEMENTO NUEVO CON PILA LLENA");
        miPila.push(60);
        System.out.println();
        
        
        System.out.println("VERIFICACION DEL ULTIMO ELEMENTO AGREGADO");
        System.out.println("El elemento de la cima es: " + miPila.peek() );
        
        System.out.println("EXTRAER VALORES DE LA PILA");
        System.out.println("Se ha extraido el valor de: " + miPila.pop());
        System.out.println("Se ha extraido el valor de: " + miPila.pop());//NUEVAMENTE
        System.out.println();
        
        System.out.println("MOSTRANDO VALORES DE LA PILA");
        miPila.mostrar();
        System.out.println("El tamaño actual de la pila es: " + miPila.tamano());
        System.out.println();
        
        System.out.println("SE EXTRAEN TODOS LOS ELEMENTOS DE LA PILA");
        
        while(!miPila.estaVacia()){
            System.out.println("Se ha extraido el valor de: " + miPila.pop());
        }
        System.out.println();
        
        
        
        miPila.pop();
        System.out.println();
        
        System.out.println("VERIFICACION DEL ULTIMO VALOR AGREGADO");
        System.out.println("El elemento de la cima es: " + miPila.peek());
        System.out.println();
        
    }
    
}
