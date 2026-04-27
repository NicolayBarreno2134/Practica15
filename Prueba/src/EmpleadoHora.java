public class EmpleadoHora extends Empleado{
    public EmpleadoHora(String nombre, int horasTrabajadas, double pagoHora) {
        super(nombre, horasTrabajadas, pagoHora);
    }
    @Override
    public double calcularSalario(){
        return  horasTrabajadas*pagoHora;
    }
}
