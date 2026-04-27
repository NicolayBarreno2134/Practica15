abstract class Empleado {
    protected String nombre;
    protected int horasTrabajadas;
    protected double pagoHora;

    public Empleado(String nombre, int horasTrabajadas, double pagoHora) {
        this.nombre = nombre;
        setHorasTrabajadas(horasTrabajadas);
        this.pagoHora = pagoHora;
    }

    public void setHorasTrabajadas(int horas) {
        if (horas >= 0) {
            this.horasTrabajadas = horas;
            System.out.println("Horas actualizadas correctamente.");
        } else {
            System.out.println("No se puede usar valores negativos. Se le asignara por defecto 0");
            this.horasTrabajadas = 0;
        }
    }
    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract double calcularSalario();


    public void mostrarDatos(){
        System.out.println("Datos del Empleado");
        System.out.println("Nombre: "+nombre);
        System.out.println("Horas Trabajadas: "+horasTrabajadas);
        System.out.println("Salario: "+calcularSalario());

    }
}
