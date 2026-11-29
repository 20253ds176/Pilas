public class Pila2 {
    
    //atributos del stack
    char [] datos=new char[4]; //donde se guardan los datos
    int tope; //posicion actual del tope

    //constructor
    public Pila2(){
        tope=-1; //para que el tope no inicie en 0 y cuando se coloque el primero incie en el dato que sigue a la derecha
    }
        //se automatiza la pila
        public void push(char dato){
            if(tope==datos.length){ //verifica que esta llena
}
        //aumenta el tope en 1 y se setea un dato nuevo
        this.tope+=1;
        this.datos[tope]=dato;
    }
    //se quita el valor y se reduce el tope
    public char pop(){
        char valor=datos[tope];
        tope-=1;
        return valor;
    }
}
