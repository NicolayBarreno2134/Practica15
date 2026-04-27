import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.print("Ingrese el nombre del empleado: ");
        String nombre= sc.nextLine();
        System.out.print("Ingrese el numero de horas trabajadas:");
        int horas=sc.nextInt();
        System.out.print("Ingrese el pago por hora: ");
        double pago= sc.nextDouble();
        EmpleadoHora empleado1=new EmpleadoHora(nombre, horas, pago);
        empleado1.mostrarDatos();
        System.out.print("Nuevas horas trabajadas: ");
        int nuevasHoras = sc.nextInt();
        empleado1.setHorasTrabajadas(nuevasHoras);
        empleado1.mostrarDatos();


    }
}
