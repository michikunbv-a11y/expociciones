package Modelo;

/**
 *
 * @author User
 */
public class PersonaPrivate {

    // ATRIBUTOS
    private int idPersona;
    private String nombres;
    private String apellidos;
    private String cedula;
    private String direccion;
    private String telefono;
    private String correoElectronico;
    private String fechaNacimiento;
    private String genero;

    // CONSTRUCTORES
    public PersonaPrivate() {
    }

    public PersonaPrivate(int idPersona, String nombres, String apellidos, String cedula, String direccion, String telefono, String correoElectronico, String fechaNacimiento, String genero) {
        this.idPersona = idPersona;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.cedula = cedula;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correoElectronico = correoElectronico;
        this.fechaNacimiento = fechaNacimiento;
        this.genero = genero;
    }

    // ENCAPSULAMIENTO: SET = ASIGNAR, GET = CONSULTAR
    public void setIdPersona(int idPersona) {
        this.idPersona = idPersona;
    }

    public int getIdPersona() {
        return idPersona;
    }

    public void setNombrePersona(String nombres) {
        this.nombres = nombres;
    }

    public String getNombresPersona() {
        return nombres;
    }

    public void setApellidosPersona(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getApellidosPersona() {
        return apellidos;
    }

    public void setCedulaPersona(String cedula) {
        this.cedula = cedula;
    }

    public String getCedulaPersona() {
        return cedula;
    }

    public void setDireccionPersona(String direccion) {
        this.direccion = direccion;
    }

    public String getDireccionPersona() {
        return direccion;
    }

    public void setTelefonoPersona(String telefono) {
        this.telefono = telefono;
    }

    public String getTelefonoPersona() {
        return telefono;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getGenero() {
        return genero;
    }

    // LOGICA DE NEGOCIO
    public void imprimir() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "--DATOS DE PERSONA--" + "\n"
                + "Nombres: " + nombres + "\n"
                + "Apellidos: " + apellidos + "\n"
                + "Cedula: " + cedula + "\n"
                + "Direccion: " + direccion + "\n"
                + "Telefono: " + telefono + "\n"
                + "Correo Electronico: " + correoElectronico + "\n"
                + "Fecha de Nacimiento: " + fechaNacimiento + "\n"
                + "Genero: " + genero;
    }

    /**
     * Valida la cédula guardada en el objeto.
     */
    public boolean validarCedula() {
        return validarCedula(cedula);
    }

    /**
     * Valida una cédula ecuatoriana de 10 dígitos (algoritmo módulo 10).
     * Devuelve true si es correcta, false en caso contrario.
     */
    public boolean validarCedula(String cedula) {
        if (cedula == null || cedula.length() != 10) {
            return false;
        }
        int sumaTotal = 0;
        for (int i = 0; i < 10; i++) {
            char c = cedula.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        for (int i = 0; i < 9; i++) {
            int digito = cedula.charAt(i) - '0';
            if (i % 2 == 0) {
                digito *= 2;
                if (digito > 9) {
                    digito -= 9;
                }
            }
            sumaTotal += digito;
        }
        int verificador = (sumaTotal % 10 == 0) ? 0 : 10 - (sumaTotal % 10);
        return (cedula.charAt(9) - '0') == verificador;
    }
}
