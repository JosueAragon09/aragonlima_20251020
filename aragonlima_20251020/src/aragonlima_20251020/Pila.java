/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aragonlima_20251020;

/**
 *
 * @author UFG
 */
public class Pila {
    
    private int[] elementos;
    private int cima;
    private int capacidad;
    
    
    
    //METODO CONSTRUCTOR DE LA CLASE PILA
    //AL INSTANCIAR UNA NUEVA VARIABLE DE TIPO PILA, ENTONCES
    //SE CREARA EN MEMORIA UN OBJETO CON LOS ATRIBUTOS QUE ESTAN
    //DENTRO DE ESTE CONSTRUCTOR
    public Pila(int tamano){       
        this.capacidad = tamano; //CANTIDAD DE ELEMENTOS QUE SE ALMACENARAN EN LA PILA
        this.elementos = new int[this.capacidad];//SE CREARA UN NUEVO ARREGLO DE TIPO ENTERO
        this.cima = -1;//EL VALOR POR DEFECTO DE LA PILA ES -1 (VACIA)
    }
    
    
    //METODO PARA VERIFICAR SI LA PILA ESTA VACIA, ES DECIR, SI NO HAY ELEMENTOS
    public boolean estaVacia(){       
        if (this.cima == -1){
            //LA CIMA NO TIENE VALORES DENTRO, ESTA VACIA
            return true;
        }else{
            //HAY VALORES EN LA PILA
            return false;
        }
    }
     
        
    //METODO PARA VERIFICAR SI LA PILA ESTA LLENA, DE ESTA MANERA TOMAR LA DECISION
    //DE NO SEGUIR ALIMENTANDO LA PILA
    public boolean estaLlena(){       
        if(this.cima == (this.capacidad -1)){
            //EL VALOR DE LA CIMA ES IGUAL A LA CANTIDAD DE ELEMENTOS
            return true;
        }else{
            //EL VALOR DE LA CIMA ES DIFERENTE A LA CANTIDAD DE ELEMENTOS
            return false;
        }    
    }   
    //DEVUELVE EL VALOR DE LA CIMA, ES DECIR EL VALOR EL ULTIMO ELEMENTO
    //QUE FUE INSERTAO AL ARREGLO
    public int tamano(){
        return this.cima + 1;
    }
        
    
    //METODO PARA INGRESAR UN ELEMENTO AL ARREGLO (PILA)
    //PRIMERO SE DEBE VERIFICAR EL TAMAÑO DE LA PILA
    //UNA VEZ VERIFICADA, SE PUEDE AGREGAR EL ELEMENTO AL ARREGLO
    public void push(int elemento){       
        //SE VERIFICA SI LA PILA ESTA LLENA
        if(estaLlena()){
            System.out.println("La pila esta llena, no puede agregar el valor: " + elemento);
            //return;
        }else{
            this.cima++;//SE INCREMENTA EL VALOR DE LA CIMA
            this.elementos[this.cima] = elemento;//sE AGREGA EL NUEVO ELEMENTO AL ARREGLO(A LA PILA)
            System.out.println("El valor: " + elemento + " fue agregado a la pila.");
        }
    }
    
    
    //METODO PARA EXTRAER UN ELEMENTO DE LA PILA (EL ULTIMO EN SER AGREGADO)
    public int pop(){       
        //SE VERIFICA QUE LA PILA NO ESTE VACIA, PARA PODER EXTRAER UN ELEMENTO
        if(estaVacia()){
            //SI ESTA VACIA, SE NOTIFICA AL USUARIO
            System.out.println("La pila esta vacia, no puede hacer la extraccion del elemento");
            //NO SE REALIZA NINGUNA ACCION
            return -1;           
        }else{
            //SI HAY ELEMENTOS QUE EXTRAER, POR LO TANTO, SE CREA UNA NUEVA VARIABLE
            //QUE ALMACENARA EL VALOR QUE SERA EXTRAIFO
            int elementoExtraido = this.elementos[this.cima];//LA NUEVA VARIABLE TIENE EL VALOR DEL ULTIMO ELEMENTO AGREGADO
            this.cima--;//SE REDUCE EL VALOR DE LA CIMA, PUES SE EXTRAJO UN ELEMENTO
            return elementoExtraido;//SE DEVUELVE AL USUARIO EL VALOR EXTRAIDO
        }
    }
    
    
    //METODO PARA VERIFICAR EL ULTIMO VALOR INSERTADO, ES DECIR, VER EL VALOR QUE SE PUEDE EXTRAER
    public int peek(){
        //SE VERIFICA SI ESTA VACIA
        if(estaVacia()){
            //SI ESTA VACIA, POR LO TANTO SE NOTIFICA AL USUARIO
            System.out.println("La pila esta vacia");
            //NO SE REALIZA NINGUNA ACCION
            return -1;
        }else{
            //SI TIENE ELEMENTOS
            //SE DEVUELVE AL USUARIO, EL ULTIMO ELEMENTO INSERTADO
            //Y QUE ES EL PROXIMO ELEMENTO A SER EXTRAIDO
            return this.elementos[this.cima];
        }
    }
    
    
    //METODO PARA IMPRIMIR LOS ELEMENTOS QUE POSEE UNA PILA
    //TODOS LOS ELEMENTOS QUE POSEE EL ARREGLO, DESDE EL ULTIMO AGREGADO
    //HASTA EL PRIMER AGREGADO
    public void mostrar(){
        //SE VERIFICA QUE LA PILA NO ESTE VACIA
        if(estaVacia()){
            //SI ESTA VACIA, SE NOTIFICA AL USUARIO
            System.out.println("La pila esta vacia");
        }else{
            //SI TIENE ELEMENTOS, SE REALIZA UNA SALIDA AL USUARIO
            System.out.print("Contenido de la pila (desde la cima hasta la base de la pila)");
            //SE INICIA UNA ESTRUCTURA DE CORCHETE "["
            System.out.print(" [ ");
            //SE RECORRE EL ARREGLO DE LA PILA PARA IMPRIMIR CADA VALOR
            //SE INICIA EL RECORRIDO DESDE LA CIMA
            //SE HACE LA ITERACION HASTA QUE LA POSICION (i) SEA "0"
            for(int i = this.cima; i >= 0; i--){
                //SE IMPRIME CADA VALOR EN SU POSICION CORRESPONDIENTE DE MANERA CONTINUA
                System.out.print(this.elementos[i]);
                //SE VERIFICA SI LA POSICION NO ES CERO
                if(i > 0){
                    //SE IMPRIME UNA COMA
                    System.out.print(" , ");
                }
                
            }
            //SE CIERRA LA ESTRUCTURA DE CORCHETE PARA LA SALIDA DEL USUARIO FINAL "]"
        System.out.print(" ] ");
        }
    }
    

    
}
