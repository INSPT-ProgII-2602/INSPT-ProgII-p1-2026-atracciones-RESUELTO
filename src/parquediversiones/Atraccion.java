package parquediversiones;

public abstract class Atraccion {

    private String nombre;
    private int capacidadMaxPersonas;
    private int diasDesdeMantenimiento;
    public static final int DIVISOR_INTENSIDAD_MAX = 5;

    public Atraccion(String nombre, int capacidadMaxPersonas, int diasDesdeMantenimiento) {
        this.nombre = Utilitaria.validarCadena(nombre);
        this.capacidadMaxPersonas = (int)Utilitaria.validarMayorACero(capacidadMaxPersonas);
        this.diasDesdeMantenimiento = (int)Utilitaria.validarMayorACero(diasDesdeMantenimiento);
    }

    public int getCapacidadMaxPersonas() {
        return capacidadMaxPersonas;
    }
    
    public AtraccionResumida getInfoResumida(){
        return new AtraccionResumida(nombre,nivelIntensidadFinal());
    }

    private double nivelIntensidadBase() {
        return (double)capacidadMaxPersonas/DIVISOR_INTENSIDAD_MAX;
    }

    public double nivelIntensidadFinal() {
        return nivelIntensidadBase()+nivelIntensidadEspecifica();
    }

    public abstract double nivelIntensidadEspecifica();

    public boolean requiereInspeccionEspecial(int diasLimite) {
        return diasDesdeMantenimiento>diasLimite;
    }

}