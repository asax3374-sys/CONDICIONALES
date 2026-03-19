import java.util.Scanner;
public class Condicionales1 {
    public static void main(String[] args) {
        
       Scanner datos = new Scanner(System.in);
       System.out.println("Ingrese un Número del 1 - 7: ");
       int numero = datos.nextInt();
        switch (numero) {
            
        case 1 -> System.out.println("Lunes");
        case 2 -> System.out.println("Martes");
        case 3 -> System.out.println("Miércoles");
        case 4 -> System.out.println("Jueves");
        case 5 -> System.out.println("Viernes");
        case 6 -> System.out.println("Sábado");
        case 7 -> System.out.println("Domingo");
        default -> System.out.println("Número Incorrecto");
       }
    }
}
