public class Estudiante extends Persona {
    private String cursoInscrito;

    public Estudiante(String nombre, String identificacion, String correo, String cursoInscrito) {
        super(nombre, identificacion, correo);
        this.cursoInscrito = cursoInscrito;
    }

    public String getCursoInscrito() {
        return cursoInscrito;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Estudiante: " + getNombre() + ", ID: " + getIdentificacion() + ", Correo: " + getCorreo() + ", Curso: " + cursoInscrito);
    }
}