public class Pila {
    
    //atributos del stack
    int [] datos=new int[4]; //donde se guardan los datos
    int tope; //posicion actual del tope

    //constructor
    public Pila(){
        tope=-1; //para que el tope no inicie en 0 y cuando se coloque el primero incie en el dato que sigue a la derecha
    }
        //se automatiza la pila
        public void push(int dato){
            if(tope==datos.length){ //verifica que esta llena
}
        //aumenta el tope en 1 y se setea un dato nuevo
        this.tope+=1;
        this.datos[tope]=dato;
    }
    //se quita el valor y se reduce el tope
    public int pop(){
        int valor=datos[tope];
        tope-=1;
        return valor;
    }
}
