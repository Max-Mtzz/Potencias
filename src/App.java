//Código elaborado por Max Martínez
import java.util.Scanner;

public class App {
    //Declaramos la funcion potencia
    public static int potencia(int a, int b){
        if(b==0) return 1;

        return a*potencia(a, b-1);
    }

    public static void main(String[] args) throws Exception {
       Scanner leer = new Scanner(System.in);

       int numero;
       int potencia;

       System.out.println("Ingresa un numero para elevarlo a una potencia: ");
       numero = leer.nextInt();
       System.out.println("Ahora ingrese la potencia a elevar: ");
       potencia = leer.nextInt();

       System.out.println(numero+" a la potencia "+potencia+" equivale a: "+potencia(numero,potencia));
    }
}
