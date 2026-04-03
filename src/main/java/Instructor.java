public class Instructor extends Persona {
    private String especialidad;

    public Instructor(String nombre, String identificacion, String correo, String especialidad) {
        super(nombre, identificacion, correo);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Instructor: " + getNombre() + ", ID: " + getIdentificacion() + ", Correo: " + getCorreo() + ", Especialidad: " + especialidad);
    }
}