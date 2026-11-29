
public class App {
    public static void main(String[] args) throws Exception {
        
        Pila pila =new Pila(); //constructor vacio
        
        pila.push(1);
        pila.push(2);
        pila.push(3);
        pila.push(4);
        
        while (pila.tope >= 0) {
            System.out.print(" "+pila.pop());      
        }
    }
}
