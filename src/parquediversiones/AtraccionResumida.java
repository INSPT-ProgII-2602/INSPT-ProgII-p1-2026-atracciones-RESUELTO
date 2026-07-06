package parquediversiones;

public class AtraccionResumida {

    private String nombre;
    private double nivelIntensidad;

    public AtraccionResumida(String nombre, double nivelIntensidad) {
        this.nombre=Utilitaria.validarCadena(nombre);
        this.nivelIntensidad=Utilitaria.validarMayorACero(nivelIntensidad);
    }

    @Override
    public String toString() {
        return "Informacion{" + "nombre=" + nombre + ", nivelIntensidad=" + nivelIntensidad + '}';
    }

}