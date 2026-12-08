package Modelo;

public class Main {

    public static void main(String[] args) {
        DocenteAbs docente = new DocenteAbs("Software", 2, true, "Diciembre",
                1, "Juan", "Perez", "0102030405", "Cuenca", "0999999999",
                "juan@correo.com", "1990-01-01", "M");

        docente.imprimir();
        System.out.println("Cédula válida: " + docente.validarCedula());
        System.out.println("Carrera: " + docente.getCarreraenseña());
    }
}
