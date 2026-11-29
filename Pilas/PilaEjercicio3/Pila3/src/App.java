
public class App {
    public static void main(String[] args) throws Exception {
        
        Pila3 pila =new Pila3(); //constructor vacio
        
        pila.push("Inicio");
        pila.push("Google");
        pila.push("YouTube");
        
        //YouTube
        System.out.println("Página actual: "+pila.peek());

        //uno atras (Google)
        pila.pop(); //quita el último elemento de la pila
        System.out.println("Página actual: "+pila.peek());

        //uno atras (Inicio)
        pila.pop();
        System.out.println("Página actual: "+pila.peek());

    }
}
