public class App {
    public static void main(String[] args) throws Exception {
        
        Pila2 pila =new Pila2(); //constructor vacio
        
        pila.push('J');
        pila.push('A');
        pila.push('V');
        pila.push('A');
        
        while (pila.tope >= 0) {
            System.out.print(" "+pila.pop());      
        }
    }
}
