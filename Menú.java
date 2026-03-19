import java.util.Scanner;
public class Menú {
    public static void main(String[] args) {
        Scanner datos = new Scanner(System.in);
        System.out.println(" ***** Menú de Opciones *****");
        System.out.println(" 1.SUMA");
        System.out.println(" 2.RESTA");
        System.out.println(" 3.MULTIPLICACION");
        System.out.println(" 4.DIVISION");
        System.out.println(" 5. SALIR");
        System.out.println(" Ingresar una Opción: ");
        int opcion = datos.nextInt();
        switch(opcion){
            case 1:
                System.out.println("Estas en SUMA...");
                System.out.println("Ingrese num1: ");
                double num1 = datos.nextDouble();
                System.out.println("Ingrese num2: ");
                double num2 = datos.nextDouble();
                double suma = num1+num2;
                System.out.println("La suma es: "+suma);
                break;
             case 2:
                System.out.println("Estas en RESTA...");
                System.out.println("Ingrese num1: ");
                double num11 = datos.nextDouble();
                System.out.println("Ingrese num2: ");
                double num22 = datos.nextDouble();
                double resta = num11-num22;
                 System.out.println("La resta es:"+resta);
                break;
             case 3:
                System.out.println("Estas en MULTIPLICACION...");
                System.out.println("Ingrese num1: ");
                double num111 = datos.nextDouble();
                System.out.println("Ingrese num2: ");
                double num222 = datos.nextDouble();
                double multiplicacion = num111*num222;
                 System.out.println("La resta es:"+multiplicacion);
                break;
             case 4:
                System.out.println("Estas en DIVISION...");
                System.out.println("Ingrese num1: ");
                double num1111 = datos.nextDouble();
                System.out.println("Ingrese num2: ");
                double num2222 = datos.nextDouble();
                double division = num1111/num2222;
                 System.out.println("La resta es:"+division);
                break;
             case 5:
                System.out.println("Gracias por usar el Sistema 😵‍💫😵‍💫🥵");
                break;
             default:
                 System.out.println("Opcion incorrecta...!!!");
            
            
        }
        
    }
  
}
