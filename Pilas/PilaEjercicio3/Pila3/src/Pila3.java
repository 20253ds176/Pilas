public class Pila3 {
    
    //atributos del stack
    String [] datos=new String[4]; //donde se guardan los datos
    int tope; //posicion actual del tope

    //constructor
    public Pila3(){
        tope=-1; 
    }
        //se automatiza la pila
        public void push(String dato){
            if(tope==datos.length){ //verifica que esta llena
}
        //aumenta el tope en 1 y se setea un dato nuevo
        this.tope+=1;
        this.datos[tope]=dato;
    }
    //se quita el valor y se reduce el tope
    public String pop(){
        String valor=datos[tope];
        tope-=1;
        return valor;
    }
    public String peek(){
        return datos[tope];
    }
}
